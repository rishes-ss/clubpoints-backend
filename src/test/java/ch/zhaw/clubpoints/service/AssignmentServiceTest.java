package ch.zhaw.clubpoints.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import ch.zhaw.clubpoints.model.Assignment;
import ch.zhaw.clubpoints.model.AssignmentStatus;
import ch.zhaw.clubpoints.model.Job;
import ch.zhaw.clubpoints.repository.AssignmentRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AssignmentServiceTest {

    @Mock
    private AssignmentRepository assignmentRepository;

    @Mock
    private MemberService memberService;

    @Mock
    private JobService jobService;

    @InjectMocks
    private AssignmentService assignmentService;

    private Job job;

    @BeforeEach
    void setUp() {

        job = new Job();
        job.setId("job1");
        job.setTitle("Foodtruck");
        job.setRequiredMembers(2);
        job.setPoints(4);
        job.setStartTime(LocalDateTime.now().plusDays(5));
        job.setEndTime(job.getStartTime().plusHours(4));
        job.setCancellationDeadline(
                LocalDateTime.now().plusDays(2));
    }

    private Assignment createAssignment(String memberId) {

        Assignment assignment = new Assignment();
        assignment.setId("assignment1");
        assignment.setMemberId(memberId);
        assignment.setJobId("job1");
        assignment.setStatus(AssignmentStatus.ASSIGNED);

        return assignment;
    }

    @Test
    void createAssignmentSuccessfully() {

        when(jobService.getJobById("job1"))
                .thenReturn(job);

        when(assignmentRepository.findByJobId("job1"))
                .thenReturn(List.of());

        when(assignmentRepository.save(any(Assignment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Assignment result =
                assignmentService.createAssignment("member1", "job1");

        assertEquals("member1", result.getMemberId());
        assertEquals("job1", result.getJobId());
        assertEquals(AssignmentStatus.ASSIGNED, result.getStatus());
        assertFalse(result.isPointsAwarded());

        verify(memberService).getMemberById("member1");
        verify(assignmentRepository).save(any(Assignment.class));
    }

    @Test
    void rejectDuplicateAssignment() {

        when(jobService.getJobById("job1"))
                .thenReturn(job);

        when(assignmentRepository.findByJobId("job1"))
                .thenReturn(List.of(createAssignment("member1")));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> assignmentService.createAssignment(
                        "member1", "job1"));

        assertEquals(HttpStatus.CONFLICT,
                exception.getStatusCode());

        verify(assignmentRepository, never())
                .save(any(Assignment.class));
    }

    @Test
    void rejectFullJob() {

        when(jobService.getJobById("job1"))
                .thenReturn(job);

        when(assignmentRepository.findByJobId("job1"))
                .thenReturn(List.of(
                        createAssignment("member1"),
                        createAssignment("member2")));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> assignmentService.createAssignment(
                        "member3", "job1"));

        assertEquals(HttpStatus.CONFLICT,
                exception.getStatusCode());

        verify(assignmentRepository, never())
                .save(any(Assignment.class));
    }

    @Test
    void rejectStartedJob() {

        job.setStartTime(LocalDateTime.now().minusHours(1));

        when(jobService.getJobById("job1"))
                .thenReturn(job);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> assignmentService.createAssignment(
                        "member1", "job1"));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());

        verify(assignmentRepository, never())
                .save(any(Assignment.class));
    }

    @Test
    void cancelAssignmentSuccessfully() {

        Assignment assignment = createAssignment("member1");

        when(assignmentRepository.findById("assignment1"))
                .thenReturn(Optional.of(assignment));

        when(jobService.getJobById("job1"))
                .thenReturn(job);

        when(assignmentRepository.save(any(Assignment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Assignment result =
                assignmentService.cancelAssignment("assignment1");

        assertEquals(AssignmentStatus.CANCELLED,
                result.getStatus());

        verify(assignmentRepository).save(assignment);
    }

    @Test
    void rejectLateCancellation() {

        job.setCancellationDeadline(
                LocalDateTime.now().minusDays(1));

        when(assignmentRepository.findById("assignment1"))
                .thenReturn(Optional.of(
                        createAssignment("member1")));

        when(jobService.getJobById("job1"))
                .thenReturn(job);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> assignmentService.cancelAssignment(
                        "assignment1"));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());

        verify(assignmentRepository, never())
                .save(any(Assignment.class));
    }

    @Test
    void assignmentNotFound() {

        when(assignmentRepository.findById("unknown"))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> assignmentService.getAssignmentById("unknown"));

        assertEquals(HttpStatus.NOT_FOUND,
                exception.getStatusCode());
    }
}