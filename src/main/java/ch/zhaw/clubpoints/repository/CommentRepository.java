package ch.zhaw.clubpoints.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import ch.zhaw.clubpoints.model.Comment;

public interface CommentRepository extends MongoRepository<Comment, String> {

    List<Comment> findByReplacementRequestIdOrderByCreatedAtAsc(
            String replacementRequestId);
}