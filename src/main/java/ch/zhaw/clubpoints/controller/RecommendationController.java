package ch.zhaw.clubpoints.controller;

import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import ch.zhaw.clubpoints.service.RecommendationService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/recommendations")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    @GetMapping("/me")
    @PreAuthorize("hasAnyRole('ADMIN', 'MEMBER')")
    public Map<String, String> getRecommendation(
            @AuthenticationPrincipal Jwt jwt) {

        String recommendation =
                recommendationService.getRecommendation(jwt.getSubject());

        return Map.of("recommendation", recommendation);
    }
}