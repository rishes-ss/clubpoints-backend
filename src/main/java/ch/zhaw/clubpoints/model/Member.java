package ch.zhaw.clubpoints.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Document(collection = "members")
public class Member {

    @Id
    private String id;

    private String firstName;
    private String lastName;
    private String email;
    private String team;
    private String auth0Id;

    private int points = 0;
    private int targetPoints = 20;

    private String role = "MEMBER";
}