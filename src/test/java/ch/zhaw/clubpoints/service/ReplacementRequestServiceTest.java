package ch.zhaw.clubpoints.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import ch.zhaw.clubpoints.model.*;
import ch.zhaw.clubpoints.repository.AssignmentRepository;
import ch.zhaw.clubpoints.repository.ReplacementRequestRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReplacementRequestServiceTest {

    @Mock
    private ReplacementRequestRepository replacementRequestRepository;

    @Mock
    private AssignmentRepository assignmentRepository;

    @Mock
    private AssignmentService assignmentService;

    @Mock
    private MemberService memberService;

    @Mock
    private JobService jobService;

    @InjectMocks
    private ReplacementRequestService replacementRequestService;

    private Assignment assignment;
    private ReplacementRequest request;
    private Job job;

    @BeforeEach
    void setUp() {

        job = new Job();
        job.setId("job1");
        job.setStartTime(LocalDateTime.now().plusDays(2));
        job.setEndTime(job.getStartTime().plusHours(4));
        job.setCancellationDeadline(
                LocalDateTime.now().minusDays(1));

        assignment = new Assignment();
        assignment.setId("assignment1");
        assignment.setMemberId("member1");
        assignment.setJobId("job1");
        assignment.setStatus(AssignmentStatus.ASSIGNED);

        request = new ReplacementRequest();
        request.setId("request1");
        request.setAssignmentId("assignment1");
        request.setRequestedBy("member1");
        request.setStatus(ReplacementRequestStatus.OPEN);
    }

    @Test
    void createReplacementRequestSuccessfully() {

        when(assignmentService.getAssignmentById("assignment1"))
                .thenReturn(assignment);

        when(jobService.getJobById("job1"))
                .thenReturn(job);

        when(replacementRequestRepository.save(
                any(ReplacementRequest.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ReplacementRequest result =
                replacementRequestService.createRequest(
                        "assignment1", "Ersatz gesucht");

        assertEquals(ReplacementRequestStatus.OPEN,
                result.getStatus());

        assertEquals("member1", result.getRequestedBy());

        assertEquals(AssignmentStatus.REPLACEMENT_REQUESTED,
                assignment.getStatus());

        verify(assignmentRepository).save(assignment);
    }

    @Test
    void rejectRequestBeforeCancellationDeadline() {

        job.setCancellationDeadline(
                LocalDateTime.now().plusDays(1));

        when(assignmentService.getAssignmentById("assignment1"))
                .thenReturn(assignment);

        when(jobService.getJobById("job1"))
                .thenReturn(job);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> replacementRequestService.createRequest(
                        "assignment1", "Ersatz gesucht"));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());

        verify(replacementRequestRepository, never())
                .save(any(ReplacementRequest.class));
    }

    @Test
    void acceptReplacementRequestSuccessfully() {

        assignment.setStatus(
                AssignmentStatus.REPLACEMENT_REQUESTED);

        when(replacementRequestRepository.findById("request1"))
                .thenReturn(Optional.of(request));

        when(assignmentService.getAssignmentById("assignment1"))
                .thenReturn(assignment);

        when(jobService.getJobById("job1"))
                .thenReturn(job);

        when(assignmentRepository.findByJobId("job1"))
                .thenReturn(List.of(assignment));

        when(replacementRequestRepository.save(
                any(ReplacementRequest.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ReplacementRequest result =
                replacementRequestService.acceptRequest(
                        "request1", "member2");

        assertEquals(ReplacementRequestStatus.ACCEPTED,
                result.getStatus());

        assertEquals("member2", result.getAcceptedBy());

        assertEquals(AssignmentStatus.REPLACED,
                assignment.getStatus());

        ArgumentCaptor<Assignment> captor =
                ArgumentCaptor.forClass(Assignment.class);

        verify(assignmentRepository, times(2))
                .save(captor.capture());

        Assignment newAssignment = captor.getAllValues().get(0);

        assertEquals("member2", newAssignment.getMemberId());
        assertEquals("job1", newAssignment.getJobId());
        assertEquals(AssignmentStatus.ASSIGNED,
                newAssignment.getStatus());
    }

    @Test
    void rejectOwnReplacementRequest() {

        when(replacementRequestRepository.findById("request1"))
                .thenReturn(Optional.of(request));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> replacementRequestService.acceptRequest(
                        "request1", "member1"));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());

        verify(assignmentRepository, never())
                .save(any(Assignment.class));
    }

    @Test
    void rejectAlreadyAcceptedRequest() {

        request.setStatus(
                ReplacementRequestStatus.ACCEPTED);

        when(replacementRequestRepository.findById("request1"))
                .thenReturn(Optional.of(request));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> replacementRequestService.acceptRequest(
                        "request1", "member2"));

        assertEquals(HttpStatus.CONFLICT,
                exception.getStatusCode());

        verify(assignmentRepository, never())
                .save(any(Assignment.class));
    }
}