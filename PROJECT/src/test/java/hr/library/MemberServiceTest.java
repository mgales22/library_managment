package hr.library;

import hr.library.model.Member;
import hr.library.model.enums.MemberStatus;
import hr.library.repository.MemberRepository;
import hr.library.service.MemberService;
import hr.library.exception.MemberNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.Optional;

public class MemberServiceTest {
    private MemberRepository memberRepository;
    private MemberService memberService;
    private Member testMember;

    @BeforeEach
    void setUp() {
        memberRepository = mock(MemberRepository.class);
        memberService = new MemberService(memberRepository);
        testMember = new Member("testuser", "password", "test@test.com", "Test", "User", "M001");
    }

    @Test
    void registerMember_NewMember_Success() {
        when(memberRepository.save(any(Member.class))).thenReturn(testMember);
        when(memberRepository.findByUsername(anyString())).thenReturn(Optional.empty());
        when(memberRepository.findByMemberNumber(anyString())).thenReturn(Optional.empty());

        Member registered = memberService.registerMember(testMember);
        assertEquals(testMember, registered);
    }

    @Test
    void suspendMember_ExistingMember_StatusChanged() {
        when(memberRepository.findById(1L)).thenReturn(Optional.of(testMember));
        memberService.suspendMember(1L);
        assertEquals(MemberStatus.SUSPENDED, testMember.getStatus());
    }
}
