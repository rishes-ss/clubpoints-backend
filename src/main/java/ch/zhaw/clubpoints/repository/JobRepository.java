package ch.zhaw.clubpoints.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import ch.zhaw.clubpoints.model.Job;

public interface JobRepository extends MongoRepository<Job, String> {

    List<Job> findByCreatedBy(String createdBy);
}