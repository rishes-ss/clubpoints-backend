package ch.zhaw.clubpoints.security;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import ch.zhaw.clubpoints.model.Member;
import ch.zhaw.clubpoints.repository.MemberRepository;
import ch.zhaw.clubpoints.repository.AssignmentRepository;

import lombok.RequiredArgsConstructor;

@Component("clubAccess")
@RequiredArgsConstructor
public class ClubAccess {

    private final MemberRepository memberRepository;
    private final AssignmentRepository assignmentRepository;

    public Member currentMember() {

        Authentication authentication =
                SecurityContextHolder.getContext()
                        .getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()) {

            throw new AccessDeniedException("Not authenticated");
        }

        return memberRepository
                .findByAuth0Id(authentication.getName())
                .orElseThrow(() -> new AccessDeniedException(
                        "Member account not linked"));
    }

    public boolean isSelf(String memberId) {

        return currentMember().getId().equals(memberId);
    }

    public boolean ownsAssignment(String assignmentId) {

        if (assignmentId == null) {
            return false;
        }

        String memberId = currentMember().getId();

        return assignmentRepository.findById(assignmentId)
                .map(assignment ->
                        memberId.equals(assignment.getMemberId()))
                .orElse(false);
    }
}