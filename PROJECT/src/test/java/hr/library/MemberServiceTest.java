package hr.library;

import hr.library.model.Member;
import hr.library.repository.MemberRepository;
import hr.library.service.MemberService;
import hr.library.exception.LibraryException;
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
    void findMemberByUsername_ExistingMember_Success() {
        when(memberRepository.findByUsername("testuser")).thenReturn(Optional.of(testMember));
        Member found = memberService.findMemberByUsername("testuser");
        assertEquals(testMember, found);
    }

    @Test
    void findMemberByUsername_NonExistingMember_ThrowsException() {
        when(memberRepository.findByUsername("nonexistent")).thenReturn(Optional.empty());
        assertThrows(LibraryException.class, () -> memberService.findMemberByUsername("nonexistent"));
    }

    @Test
    void findMemberById_ExistingMember_Success() {
        when(memberRepository.findById(1L)).thenReturn(Optional.of(testMember));
        Member found = memberService.findMemberById(1L);
        assertEquals(testMember, found);
    }

    @Test
    void findMemberById_NonExistingMember_ThrowsException() {
        when(memberRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(LibraryException.class, () -> memberService.findMemberById(1L));
    }
}