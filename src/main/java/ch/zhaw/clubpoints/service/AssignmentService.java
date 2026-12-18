package ch.zhaw.clubpoints.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import ch.zhaw.clubpoints.model.Assignment;
import ch.zhaw.clubpoints.model.AssignmentStatus;
import ch.zhaw.clubpoints.model.Job;
import ch.zhaw.clubpoints.repository.AssignmentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final MemberService memberService;
    private final JobService jobService;

    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    public Assignment getAssignmentById(String id) {

        return assignmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Assignment not found"));
    }

    public List<Assignment> getAssignmentsByMember(String memberId) {
        memberService.getMemberById(memberId);
        return assignmentRepository.findByMemberId(memberId);
    }

    public List<Assignment> getAssignmentsByJob(String jobId) {
        jobService.getJobById(jobId);
        return assignmentRepository.findByJobId(jobId);
    }

    public synchronized Assignment createAssignment(
            String memberId, String jobId) {

        memberService.getMemberById(memberId);

        Job job = jobService.getJobById(jobId);

        if (!LocalDateTime.now().isBefore(job.getStartTime())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Job has already started");
        }

        List<Assignment> activeAssignments =
                assignmentRepository.findByJobId(jobId)
                        .stream()
                        .filter(assignment ->
                                assignment.getStatus()
                                        == AssignmentStatus.ASSIGNED
                                || assignment.getStatus()
                                        == AssignmentStatus.REPLACEMENT_REQUESTED)
                        .toList();

        boolean alreadyAssigned = activeAssignments.stream()
                .anyMatch(assignment ->
                        assignment.getMemberId().equals(memberId));

        if (alreadyAssigned) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Member is already assigned");
        }

        if (activeAssignments.size() >= job.getRequiredMembers()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Job is already full");
        }

        Assignment assignment = new Assignment();
        assignment.setMemberId(memberId);
        assignment.setJobId(jobId);
        assignment.setAssignedAt(LocalDateTime.now());
        assignment.setStatus(AssignmentStatus.ASSIGNED);
        assignment.setPointsAwarded(false);

        return assignmentRepository.save(assignment);
    }

    public synchronized Assignment cancelAssignment(String id) {

        Assignment assignment = getAssignmentById(id);

        if (assignment.getStatus() != AssignmentStatus.ASSIGNED) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Assignment cannot be cancelled");
        }

        Job job = jobService.getJobById(assignment.getJobId());

        if (!LocalDateTime.now()
                .isBefore(job.getCancellationDeadline())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cancellation deadline passed. Request a replacement");
        }

        assignment.setStatus(AssignmentStatus.CANCELLED);

        return assignmentRepository.save(assignment);
    }
}