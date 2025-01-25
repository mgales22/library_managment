package hr.library.service;

import hr.library.exception.LibraryException;
import hr.library.model.Member;
import hr.library.model.enums.MemberStatus;
import hr.library.repository.MemberRepository;
import hr.library.util.JPAUtil;
import jakarta.persistence.EntityManager;

import java.util.List;

public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // Autentikacija
    public Member findMemberByUsername(String username) {
        return memberRepository.findByUsername(username)
                .orElseThrow(() -> new LibraryException("Member not found"));
    }

    // Member može vidjeti svoje podatke
    public Member findMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new LibraryException("Member not found"));
    }

    public Member registerMember(Member member) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (memberRepository.findByUsername(member.getUsername()).isPresent()) {
                throw new LibraryException("Username already exists");
            }
            Member savedMember = memberRepository.save(member);
            em.getTransaction().commit();
            return savedMember;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new LibraryException("Registration failed: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public void suspendMember(Long memberId, String reason) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found"));
        member.setStatus(MemberStatus.SUSPENDED);
        memberRepository.save(member);
    }

    public void deleteMember(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found"));
        memberRepository.delete(member);
    }
}