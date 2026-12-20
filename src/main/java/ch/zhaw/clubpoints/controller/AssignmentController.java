package ch.zhaw.clubpoints.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.access.prepost.PreAuthorize;
import ch.zhaw.clubpoints.model.Assignment;
import ch.zhaw.clubpoints.service.AssignmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @GetMapping
    public List<Assignment> getAllAssignments() {
        return assignmentService.getAllAssignments();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or @clubAccess.ownsAssignment(#id)")
    public Assignment getAssignmentById(@PathVariable String id) {
        return assignmentService.getAssignmentById(id);
}

    @GetMapping("/member/{memberId}")
    @PreAuthorize("hasRole('ADMIN') or @clubAccess.isSelf(#memberId)")
    public List<Assignment> getAssignmentsByMember(
        @PathVariable String memberId) {

    return assignmentService.getAssignmentsByMember(memberId);
}

    @GetMapping("/job/{jobId}")
    public List<Assignment> getAssignmentsByJob(
            @PathVariable String jobId) {

        return assignmentService.getAssignmentsByJob(jobId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Assignment createAssignment(
            @RequestBody AssignmentRequest request) {

        return assignmentService.createAssignment(
                request.memberId(),
                request.jobId());
    }

    @PutMapping("/{id}/cancel")
    @PreAuthorize("hasRole('ADMIN') or @clubAccess.ownsAssignment(#id)")
    public Assignment cancelAssignment(@PathVariable String id) {
        return assignmentService.cancelAssignment(id);
}

    public record AssignmentRequest(
            String memberId,
            String jobId) {
    }
}