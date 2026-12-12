package ch.zhaw.clubpoints.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import ch.zhaw.clubpoints.model.ReplacementRequest;
import ch.zhaw.clubpoints.model.ReplacementRequestStatus;

public interface ReplacementRequestRepository
        extends MongoRepository<ReplacementRequest, String> {

    List<ReplacementRequest> findByStatus(
            ReplacementRequestStatus status);

    List<ReplacementRequest> findByRequestedBy(String requestedBy);

    List<ReplacementRequest> findByAssignmentId(String assignmentId);
}