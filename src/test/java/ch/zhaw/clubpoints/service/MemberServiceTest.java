package ch.zhaw.clubpoints.service;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import ch.zhaw.clubpoints.model.Member;
import ch.zhaw.clubpoints.repository.MemberRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MemberServiceTest {

    @Mock
    private MemberRepository memberRepository;

    @InjectMocks
    private MemberService memberService;

    @Test
    void createMemberSuccessfully() {

        Member member = new Member();
        member.setFirstName("Max");
        member.setLastName("Muster");
        member.setEmail("max@example.com");

        when(memberRepository.findByEmail(member.getEmail()))
                .thenReturn(Optional.empty());

        when(memberRepository.save(any(Member.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Member result = memberService.createMember(member);

        assertEquals("Max", result.getFirstName());
        assertEquals(0, result.getPoints());
        assertEquals(20, result.getTargetPoints());
        assertEquals("MEMBER", result.getRole());

        verify(memberRepository).save(member);
    }

    @Test
    void rejectDuplicateEmail() {

        Member member = new Member();
        member.setEmail("max@example.com");

        when(memberRepository.findByEmail(member.getEmail()))
                .thenReturn(Optional.of(new Member()));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> memberService.createMember(member));

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());

        verify(memberRepository, never()).save(any(Member.class));
    }

    @Test
    void memberNotFound() {

        when(memberRepository.findById("unknown"))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> memberService.getMemberById("unknown"));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }
}