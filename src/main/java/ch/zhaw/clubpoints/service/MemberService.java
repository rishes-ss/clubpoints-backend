package ch.zhaw.clubpoints.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import ch.zhaw.clubpoints.model.Member;
import ch.zhaw.clubpoints.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Member getMemberById(String id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Member not found"));
    }

    public Member createMember(Member member) {

        if (memberRepository.findByEmail(member.getEmail()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already exists");
        }

        member.setId(null);
        member.setPoints(0);
        member.setTargetPoints(20);
        member.setRole("MEMBER");
        member.setAuth0Id(null);

        return memberRepository.save(member);
    }

    public Member updateMember(String id, Member updatedMember) {

        Member member = getMemberById(id);

        memberRepository.findByEmail(updatedMember.getEmail())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "Email already exists");
                });

        member.setFirstName(updatedMember.getFirstName());
        member.setLastName(updatedMember.getLastName());
        member.setEmail(updatedMember.getEmail());
        member.setTeam(updatedMember.getTeam());

        return memberRepository.save(member);
    }
}