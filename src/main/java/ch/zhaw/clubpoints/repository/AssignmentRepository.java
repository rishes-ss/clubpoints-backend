package ch.zhaw.clubpoints.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import ch.zhaw.clubpoints.model.Assignment;
import ch.zhaw.clubpoints.model.AssignmentStatus;

public interface AssignmentRepository extends MongoRepository<Assignment, String> {

    List<Assignment> findByMemberId(String memberId);

    List<Assignment> findByJobId(String jobId);

    List<Assignment> findByMemberIdAndStatus(
            String memberId, AssignmentStatus status);

    List<Assignment> findByJobIdAndStatus(
            String jobId, AssignmentStatus status);
}