package ch.zhaw.clubpoints.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Document(collection = "replacementRequests")
public class ReplacementRequest {

    @Id
    private String id;

    private String assignmentId;
    private String requestedBy;
    private String acceptedBy;

    private String message;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime acceptedAt;

    private ReplacementRequestStatus status =
            ReplacementRequestStatus.OPEN;
}