package ch.zhaw.clubpoints.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Document(collection = "assignments")
public class Assignment {

    @Id
    private String id;

    private String memberId;
    private String jobId;

    private LocalDateTime assignedAt = LocalDateTime.now();

    private AssignmentStatus status = AssignmentStatus.ASSIGNED;

    private boolean pointsAwarded = false;
}