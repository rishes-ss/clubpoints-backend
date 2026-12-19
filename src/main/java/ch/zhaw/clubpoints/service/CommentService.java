package ch.zhaw.clubpoints.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import ch.zhaw.clubpoints.model.Comment;
import ch.zhaw.clubpoints.repository.CommentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final MemberService memberService;
    private final ReplacementRequestService replacementRequestService;

    public List<Comment> getCommentsByRequest(String requestId) {

        replacementRequestService.getRequestById(requestId);

        return commentRepository
                .findByReplacementRequestIdOrderByCreatedAtAsc(
                        requestId);
    }

    public Comment createComment(
            String requestId,
            String memberId,
            String message) {

        if (memberId == null || memberId.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Member ID is required");
        }

        memberService.getMemberById(memberId);
        replacementRequestService.getRequestById(requestId);

        if (message == null || message.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Comment message is required");
        }

        if (message.length() > 1000) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Comment must not exceed 1000 characters");
        }

        Comment comment = new Comment();
        comment.setReplacementRequestId(requestId);
        comment.setMemberId(memberId);
        comment.setMessage(message.trim());
        comment.setCreatedAt(LocalDateTime.now());

        return commentRepository.save(comment);
    }
}