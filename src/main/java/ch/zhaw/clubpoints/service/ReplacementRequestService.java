package ch.zhaw.clubpoints.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import ch.zhaw.clubpoints.model.Assignment;
import ch.zhaw.clubpoints.model.AssignmentStatus;
import ch.zhaw.clubpoints.model.Job;
import ch.zhaw.clubpoints.model.ReplacementRequest;
import ch.zhaw.clubpoints.model.ReplacementRequestStatus;
import ch.zhaw.clubpoints.repository.AssignmentRepository;
import ch.zhaw.clubpoints.repository.ReplacementRequestRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReplacementRequestService {

    private final ReplacementRequestRepository replacementRequestRepository;
    private final AssignmentRepository assignmentRepository;
    private final AssignmentService assignmentService;
    private final MemberService memberService;
    private final JobService jobService;

    public List<ReplacementRequest> getAllRequests() {
        return replacementRequestRepository.findAll();
    }

    public ReplacementRequest getRequestById(String id) {

        return replacementRequestRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Replacement request not found"));
    }

    public List<ReplacementRequest> getOpenRequests() {

        return replacementRequestRepository
                .findByStatus(ReplacementRequestStatus.OPEN)
                .stream()
                .filter(request -> {
                    Assignment assignment = assignmentService
                            .getAssignmentById(request.getAssignmentId());

                    Job job = jobService
                            .getJobById(assignment.getJobId());

                    return assignment.getStatus()
                            == AssignmentStatus.REPLACEMENT_REQUESTED
                            && LocalDateTime.now()
                                    .isBefore(job.getStartTime());
                })
                .toList();
    }

    @Transactional
    public ReplacementRequest createRequest(
            String assignmentId, String message) {

        Assignment assignment =
                assignmentService.getAssignmentById(assignmentId);

        if (assignment.getStatus() != AssignmentStatus.ASSIGNED) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Assignment is not available for replacement");
        }

        Job job = jobService.getJobById(assignment.getJobId());

        LocalDateTime now = LocalDateTime.now();

        if (now.isBefore(job.getCancellationDeadline())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Assignment can still be cancelled directly");
        }

        if (!now.isBefore(job.getStartTime())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Job has already started");
        }

        ReplacementRequest request = new ReplacementRequest();
        request.setAssignmentId(assignmentId);
        request.setRequestedBy(assignment.getMemberId());
        request.setMessage(message);
        request.setCreatedAt(now);
        request.setStatus(ReplacementRequestStatus.OPEN);

        assignment.setStatus(
                AssignmentStatus.REPLACEMENT_REQUESTED);

        assignmentRepository.save(assignment);

        return replacementRequestRepository.save(request);
    }

    @Transactional
    public ReplacementRequest acceptRequest(
            String requestId, String memberId) {

        ReplacementRequest request = getRequestById(requestId);

        if (request.getStatus() != ReplacementRequestStatus.OPEN) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Replacement request is not open");
        }

        if (memberId == null || memberId.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Member ID is required");
        }

        memberService.getMemberById(memberId);

        if (memberId.equals(request.getRequestedBy())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot accept your own replacement request");
        }

        Assignment originalAssignment =
                assignmentService.getAssignmentById(
                        request.getAssignmentId());

        if (originalAssignment.getStatus()
                != AssignmentStatus.REPLACEMENT_REQUESTED) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Assignment is not awaiting replacement");
        }

        Job job = jobService.getJobById(
                originalAssignment.getJobId());

        if (!LocalDateTime.now().isBefore(job.getStartTime())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Job has already started");
        }

        boolean alreadyAssigned =
                assignmentRepository.findByJobId(job.getId())
                        .stream()
                        .anyMatch(assignment ->
                                memberId.equals(assignment.getMemberId())
                                && (assignment.getStatus()
                                        == AssignmentStatus.ASSIGNED
                                    || assignment.getStatus()
                                        == AssignmentStatus.REPLACEMENT_REQUESTED));

        if (alreadyAssigned) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Member is already assigned to this job");
        }

        Assignment newAssignment = new Assignment();
        newAssignment.setMemberId(memberId);
        newAssignment.setJobId(job.getId());
        newAssignment.setAssignedAt(LocalDateTime.now());
        newAssignment.setStatus(AssignmentStatus.ASSIGNED);
        newAssignment.setPointsAwarded(false);

        assignmentRepository.save(newAssignment);

        originalAssignment.setStatus(AssignmentStatus.REPLACED);
        assignmentRepository.save(originalAssignment);

        request.setAcceptedBy(memberId);
        request.setAcceptedAt(LocalDateTime.now());
        request.setStatus(ReplacementRequestStatus.ACCEPTED);

        return replacementRequestRepository.save(request);
    }
}