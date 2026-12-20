package ch.zhaw.clubpoints.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.access.prepost.PreAuthorize;
import ch.zhaw.clubpoints.model.Comment;
import ch.zhaw.clubpoints.service.CommentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/replacement-requests/{requestId}/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping
    public List<Comment> getComments(
            @PathVariable String requestId) {

        return commentService.getCommentsByRequest(requestId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Comment createComment(
            @PathVariable String requestId,
            @RequestBody CommentRequest request) {

        return commentService.createComment(
                requestId,
                request.memberId(),
                request.message());
    }

    public record CommentRequest(
            String memberId,
            String message) {
    }
}