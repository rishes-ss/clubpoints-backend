package ch.zhaw.clubpoints.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.access.prepost.PreAuthorize;
import ch.zhaw.clubpoints.model.ReplacementRequest;
import ch.zhaw.clubpoints.service.ReplacementRequestService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/replacement-requests")
@RequiredArgsConstructor
public class ReplacementRequestController {

    private final ReplacementRequestService replacementRequestService;

    @GetMapping
    public List<ReplacementRequest> getAllRequests() {
        return replacementRequestService.getAllRequests();
    }

    @GetMapping("/open")
    public List<ReplacementRequest> getOpenRequests() {
        return replacementRequestService.getOpenRequests();
    }

    @GetMapping("/{id}")
    public ReplacementRequest getRequestById(
            @PathVariable String id) {

        return replacementRequestService.getRequestById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN') or @clubAccess.ownsAssignment(#request.assignmentId())")
    public ReplacementRequest createRequest(
        @RequestBody CreateReplacementRequest request) {

        return replacementRequestService.createRequest(
            request.assignmentId(),
            request.message());
}

    @PutMapping("/{id}/accept")
    @PreAuthorize("@clubAccess.isSelf(#request.memberId())")
    public ReplacementRequest acceptRequest(
        @PathVariable String id,
        @RequestBody AcceptReplacementRequest request) {

    return replacementRequestService.acceptRequest(
            id,
            request.memberId());
}

    public record CreateReplacementRequest(
            String assignmentId,
            String message) {
    }

    public record AcceptReplacementRequest(
            String memberId) {
    }
}