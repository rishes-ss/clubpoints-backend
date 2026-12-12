package ch.zhaw.clubpoints.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import ch.zhaw.clubpoints.model.Member;

public interface MemberRepository extends MongoRepository<Member, String> {

    Optional<Member> findByEmail(String email);

    Optional<Member> findByAuth0Id(String auth0Id);
}