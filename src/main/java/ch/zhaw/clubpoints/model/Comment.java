package ch.zhaw.clubpoints.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Document(collection = "comments")
public class Comment {

    @Id
    private String id;

    private String replacementRequestId;
    private String memberId;
    private String message;

    private LocalDateTime createdAt = LocalDateTime.now();
}