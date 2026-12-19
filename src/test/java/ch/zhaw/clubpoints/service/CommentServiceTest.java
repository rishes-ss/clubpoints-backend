package ch.zhaw.clubpoints.service;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import ch.zhaw.clubpoints.model.Comment;
import ch.zhaw.clubpoints.repository.CommentRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommentServiceTest {

    @Mock
    private CommentRepository commentRepository;

    @Mock
    private MemberService memberService;

    @Mock
    private ReplacementRequestService replacementRequestService;

    @InjectMocks
    private CommentService commentService;

    @Test
    void createCommentSuccessfully() {

        when(commentRepository.save(any(Comment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Comment result = commentService.createComment(
                "request1",
                "member1",
                "Ich kann den Einsatz übernehmen.");

        assertEquals("request1",
                result.getReplacementRequestId());

        assertEquals("member1", result.getMemberId());

        assertEquals("Ich kann den Einsatz übernehmen.",
                result.getMessage());

        assertNotNull(result.getCreatedAt());

        verify(commentRepository).save(any(Comment.class));
    }

    @Test
    void rejectEmptyComment() {

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> commentService.createComment(
                        "request1", "member1", ""));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());

        verify(commentRepository, never())
                .save(any(Comment.class));
    }

    @Test
    void rejectTooLongComment() {

        String message = "a".repeat(1001);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> commentService.createComment(
                        "request1", "member1", message));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());

        verify(commentRepository, never())
                .save(any(Comment.class));
    }

    @Test
    void getCommentsSuccessfully() {

        Comment comment = new Comment();
        comment.setMessage("Ich übernehme den Einsatz.");

        when(commentRepository
                .findByReplacementRequestIdOrderByCreatedAtAsc(
                        "request1"))
                .thenReturn(List.of(comment));

        List<Comment> result =
                commentService.getCommentsByRequest("request1");

        assertEquals(1, result.size());

        assertEquals("Ich übernehme den Einsatz.",
                result.get(0).getMessage());
    }
}