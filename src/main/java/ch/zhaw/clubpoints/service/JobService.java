package ch.zhaw.clubpoints.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import ch.zhaw.clubpoints.model.Job;
import ch.zhaw.clubpoints.repository.JobRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobById(String id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Job not found"));
    }

    public Job createJob(Job job) {

        validateJob(job);

        job.setId(null);
        job.setCreatedBy(null);

        return jobRepository.save(job);
    }

    public Job updateJob(String id, Job updatedJob) {

        Job job = getJobById(id);

        validateJob(updatedJob);

        job.setTitle(updatedJob.getTitle());
        job.setDescription(updatedJob.getDescription());
        job.setLocation(updatedJob.getLocation());
        job.setStartTime(updatedJob.getStartTime());
        job.setEndTime(updatedJob.getEndTime());
        job.setCancellationDeadline(
                updatedJob.getCancellationDeadline());
        job.setPoints(updatedJob.getPoints());
        job.setRequiredMembers(updatedJob.getRequiredMembers());

        return jobRepository.save(job);
    }

    private void validateJob(Job job) {

        if (job.getTitle() == null || job.getTitle().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Job title is required");
        }

        if (job.getStartTime() == null ||
                job.getEndTime() == null ||
                job.getCancellationDeadline() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "All dates are required");
        }

        if (!job.getEndTime().isAfter(job.getStartTime())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End time must be after start time");
        }

        if (!job.getCancellationDeadline()
                .isBefore(job.getStartTime())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cancellation deadline must be before start time");
        }

        if (job.getPoints() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Points must be greater than zero");
        }

        if (job.getRequiredMembers() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "At least one member is required");
        }
    }
}