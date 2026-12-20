package ch.zhaw.clubpoints.controller;

import org.springframework.web.bind.annotation.*;


import ch.zhaw.clubpoints.model.Member;
import ch.zhaw.clubpoints.security.ClubAccess;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class AccountController {

    private final ClubAccess clubAccess;

    @GetMapping("/me")
    public AccountResponse getCurrentMember() {

        Member member = clubAccess.currentMember();

        return new AccountResponse(
                member.getId(),
                member.getFirstName(),
                member.getLastName(),
                member.getEmail(),
                member.getTeam(),
                member.getRole(),
                member.getPoints(),
                member.getTargetPoints());
    }

    public record AccountResponse(
            String id,
            String firstName,
            String lastName,
            String email,
            String team,
            String role,
            int points,
            int targetPoints) {
    }
}