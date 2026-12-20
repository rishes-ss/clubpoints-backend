package ch.zhaw.clubpoints.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import ch.zhaw.clubpoints.model.Member;
import ch.zhaw.clubpoints.service.MemberService;
import org.springframework.security.access.prepost.PreAuthorize;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping
    public List<Member> getAllMembers() {
        return memberService.getAllMembers();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or @clubAccess.isSelf(#id)")
    public Member getMemberById(@PathVariable String id) {
        return memberService.getMemberById(id);
}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Member createMember(@RequestBody Member member) {
        return memberService.createMember(member);
    }

    @PutMapping("/{id}")
    public Member updateMember(
            @PathVariable String id,
            @RequestBody Member member) {

        return memberService.updateMember(id, member);
    }
}