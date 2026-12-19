package ch.zhaw.clubpoints.service;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import ch.zhaw.clubpoints.model.*;
import ch.zhaw.clubpoints.repository.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PointsServiceTest {

    @Mock
    private MemberRepository memberRepository;

    @Mock
    private AssignmentRepository assignmentRepository;

    @Mock
    private ReplacementRequestRepository replacementRequestRepository;

    @Mock
    private MemberService memberService;

    @Mock
    private AssignmentService assignmentService;

    @Mock
    private JobService jobService;

    @InjectMocks
    private PointsService pointsService;

    private Member member;
    private Assignment assignment;
    private Job job;

    @BeforeEach
    void setUp() {

        member = new Member();
        member.setId("member1");
        member.setPoints(0);
        member.setTargetPoints(20);

        assignment = new Assignment();
        assignment.setId("assignment1");
        assignment.setMemberId("member1");
        assignment.setJobId("job1");
        assignment.setStatus(AssignmentStatus.ASSIGNED);
        assignment.setPointsAwarded(false);

        job = new Job();
        job.setId("job1");
        job.setPoints(4);
        job.setStartTime(LocalDateTime.now().minusHours(5));
        job.setEndTime(LocalDateTime.now().minusHours(1));
    }

    @Test
    void getPointsSummarySuccessfully() {

        member.setPoints(12);

        when(memberService.getMemberById("member1"))
                .thenReturn(member);

        var result = pointsService.getPointsSummary("member1");

        assertEquals(12, result.points());
        assertEquals(20, result.targetPoints());
        assertEquals(8, result.remainingPoints());
        assertEquals(160, result.amountDueChf());
    }

    @Test
    void noNegativeRemainingPoints() {

        member.setPoints(25);

        when(memberService.getMemberById("member1"))
                .thenReturn(member);

        var result = pointsService.getPointsSummary("member1");

        assertEquals(0, result.remainingPoints());
        assertEquals(0, result.amountDueChf());
    }

    @Test
    void completeAssignmentSuccessfully() {

        when(assignmentService.getAssignmentById("assignment1"))
                .thenReturn(assignment);

        when(jobService.getJobById("job1"))
                .thenReturn(job);

        when(memberService.getMemberById("member1"))
                .thenReturn(member);

        when(replacementRequestRepository
                .findByAssignmentId("assignment1"))
                .thenReturn(List.of());

        when(assignmentRepository.save(any(Assignment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Assignment result =
                pointsService.completeAssignment("assignment1");

        assertEquals(4, member.getPoints());
        assertTrue(result.isPointsAwarded());
        assertEquals(AssignmentStatus.COMPLETED,
                result.getStatus());

        verify(memberRepository).save(member);
        verify(assignmentRepository).save(assignment);
    }

    @Test
    void rejectDuplicatePoints() {

        assignment.setPointsAwarded(true);
        assignment.setStatus(AssignmentStatus.COMPLETED);

        when(assignmentService.getAssignmentById("assignment1"))
                .thenReturn(assignment);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> pointsService.completeAssignment("assignment1"));

        assertEquals(HttpStatus.CONFLICT,
                exception.getStatusCode());

        verify(memberRepository, never())
                .save(any(Member.class));
    }

    @Test
    void rejectCompletionBeforeJobEnds() {

        job.setEndTime(LocalDateTime.now().plusHours(2));

        when(assignmentService.getAssignmentById("assignment1"))
                .thenReturn(assignment);

        when(jobService.getJobById("job1"))
                .thenReturn(job);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> pointsService.completeAssignment("assignment1"));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());

        verify(memberRepository, never())
                .save(any(Member.class));
    }

    @Test
    void markNoShowSuccessfully() {

        when(assignmentService.getAssignmentById("assignment1"))
                .thenReturn(assignment);

        when(jobService.getJobById("job1"))
                .thenReturn(job);

        when(replacementRequestRepository
                .findByAssignmentId("assignment1"))
                .thenReturn(List.of());

        when(assignmentRepository.save(any(Assignment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Assignment result =
                pointsService.markNoShow("assignment1");

        assertEquals(AssignmentStatus.NO_SHOW,
                result.getStatus());

        assertFalse(result.isPointsAwarded());

        verify(memberRepository, never())
                .save(any(Member.class));
    }

    @Test
    void expireOpenReplacementRequest() {

        assignment.setStatus(
                AssignmentStatus.REPLACEMENT_REQUESTED);

        ReplacementRequest request = new ReplacementRequest();
        request.setAssignmentId("assignment1");
        request.setStatus(ReplacementRequestStatus.OPEN);

        when(assignmentService.getAssignmentById("assignment1"))
                .thenReturn(assignment);

        when(jobService.getJobById("job1"))
                .thenReturn(job);

        when(replacementRequestRepository
                .findByAssignmentId("assignment1"))
                .thenReturn(List.of(request));

        pointsService.markNoShow("assignment1");

        assertEquals(ReplacementRequestStatus.EXPIRED,
                request.getStatus());

        verify(replacementRequestRepository).save(request);
    }
}