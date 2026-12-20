package ch.zhaw.clubpoints.controller;

import org.springframework.web.bind.annotation.*;

import org.springframework.security.access.prepost.PreAuthorize;
import ch.zhaw.clubpoints.model.Assignment;
import ch.zhaw.clubpoints.service.PointsService;
import ch.zhaw.clubpoints.service.PointsService.PointsSummary;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PointsController {

    private final PointsService pointsService;

    @GetMapping("/members/{memberId}/points")
    @PreAuthorize("hasRole('ADMIN') or @clubAccess.isSelf(#memberId)")
    public PointsSummary getPointsSummary(
        @PathVariable String memberId) {

    return pointsService.getPointsSummary(memberId);
}

    @PutMapping("/assignments/{id}/complete")
    public Assignment completeAssignment(
            @PathVariable String id) {

        return pointsService.completeAssignment(id);
    }

    @PutMapping("/assignments/{id}/no-show")
    public Assignment markNoShow(
            @PathVariable String id) {

        return pointsService.markNoShow(id);
    }
}