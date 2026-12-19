package ch.zhaw.clubpoints.service;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import ch.zhaw.clubpoints.model.*;
import ch.zhaw.clubpoints.repository.AssignmentRepository;
import ch.zhaw.clubpoints.repository.MemberRepository;
import ch.zhaw.clubpoints.repository.ReplacementRequestRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PointsService {

    private final MemberRepository memberRepository;
    private final AssignmentRepository assignmentRepository;
    private final ReplacementRequestRepository replacementRequestRepository;

    private final MemberService memberService;
    private final AssignmentService assignmentService;
    private final JobService jobService;

    private static final int CHF_PER_POINT = 20;

    public PointsSummary getPointsSummary(String memberId) {

        Member member = memberService.getMemberById(memberId);

        int remainingPoints = Math.max(
                member.getTargetPoints() - member.getPoints(), 0);

        return new PointsSummary(
                member.getId(),
                member.getPoints(),
                member.getTargetPoints(),
                remainingPoints,
                remainingPoints * CHF_PER_POINT);
    }

    @Transactional
    public Assignment completeAssignment(String assignmentId) {

        Assignment assignment =
                assignmentService.getAssignmentById(assignmentId);

        validateAssignment(assignment);

        Job job = jobService.getJobById(assignment.getJobId());

        Member member = memberService.getMemberById(
                assignment.getMemberId());

        member.setPoints(member.getPoints() + job.getPoints());

        memberRepository.save(member);

        expireReplacementRequests(assignment);

        assignment.setStatus(AssignmentStatus.COMPLETED);
        assignment.setPointsAwarded(true);

        return assignmentRepository.save(assignment);
    }

    @Transactional
    public Assignment markNoShow(String assignmentId) {

        Assignment assignment =
                assignmentService.getAssignmentById(assignmentId);

        validateAssignment(assignment);

        expireReplacementRequests(assignment);

        assignment.setStatus(AssignmentStatus.NO_SHOW);
        assignment.setPointsAwarded(false);

        return assignmentRepository.save(assignment);
    }

    private void validateAssignment(Assignment assignment) {

        if (assignment.isPointsAwarded()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Points have already been awarded");
        }

        if (assignment.getStatus() != AssignmentStatus.ASSIGNED
                && assignment.getStatus()
                    != AssignmentStatus.REPLACEMENT_REQUESTED) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Assignment cannot be completed");
        }

        Job job = jobService.getJobById(assignment.getJobId());

        if (LocalDateTime.now().isBefore(job.getEndTime())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Job has not ended yet");
        }
    }

    private void expireReplacementRequests(Assignment assignment) {

        replacementRequestRepository
                .findByAssignmentId(assignment.getId())
                .stream()
                .filter(request -> request.getStatus()
                        == ReplacementRequestStatus.OPEN)
                .forEach(request -> {
                    request.setStatus(
                            ReplacementRequestStatus.EXPIRED);

                    replacementRequestRepository.save(request);
                });
    }

    public record PointsSummary(
            String memberId,
            int points,
            int targetPoints,
            int remainingPoints,
            int amountDueChf) {
    }
}