package ch.zhaw.clubpoints.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import ch.zhaw.clubpoints.model.Job;
import ch.zhaw.clubpoints.repository.JobRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JobServiceTest {

    @Mock
    private JobRepository jobRepository;

    @InjectMocks
    private JobService jobService;

    private Job createValidJob() {

        Job job = new Job();
        job.setTitle("Foodtruck");
        job.setDescription("Getränke verkaufen");
        job.setLocation("Clubhaus");
        job.setStartTime(LocalDateTime.now().plusDays(5));
        job.setEndTime(job.getStartTime().plusHours(4));
        job.setCancellationDeadline(
                job.getStartTime().minusDays(2));
        job.setPoints(4);
        job.setRequiredMembers(3);

        return job;
    }

    @Test
    void createJobSuccessfully() {

        Job job = createValidJob();

        when(jobRepository.save(any(Job.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Job result = jobService.createJob(job);

        assertEquals("Foodtruck", result.getTitle());
        assertEquals(4, result.getPoints());
        assertEquals(3, result.getRequiredMembers());

        verify(jobRepository).save(job);
    }

    @Test
    void rejectEmptyTitle() {

        Job job = createValidJob();
        job.setTitle("");

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> jobService.createJob(job));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());

        verify(jobRepository, never()).save(any(Job.class));
    }

    @Test
    void rejectNegativePoints() {

        Job job = createValidJob();
        job.setPoints(-4);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> jobService.createJob(job));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());

        verify(jobRepository, never()).save(any(Job.class));
    }

    @Test
    void rejectInvalidEndTime() {

        Job job = createValidJob();
        job.setEndTime(job.getStartTime().minusHours(1));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> jobService.createJob(job));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());
    }

    @Test
    void rejectInvalidCancellationDeadline() {

        Job job = createValidJob();
        job.setCancellationDeadline(
                job.getStartTime().plusDays(1));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> jobService.createJob(job));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());
    }

    @Test
    void rejectInvalidRequiredMembers() {

        Job job = createValidJob();
        job.setRequiredMembers(0);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> jobService.createJob(job));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());
    }

    @Test
    void jobNotFound() {

        when(jobRepository.findById("unknown"))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> jobService.getJobById("unknown"));

        assertEquals(HttpStatus.NOT_FOUND,
                exception.getStatusCode());
    }
}