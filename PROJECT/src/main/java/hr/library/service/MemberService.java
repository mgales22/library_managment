package hr.library.service;

import hr.library.exception.LibraryException;
import hr.library.model.Member;
import hr.library.repository.MemberRepository;
import hr.library.util.JPAUtil;
import jakarta.persistence.EntityManager;

import java.util.List;

/**
 * Service for managing member operations.
 */
public class MemberService {
    private final MemberRepository memberRepository;

    /**
     * Instantiates a new {@link MemberService} object.
     *
     * @param memberRepository the {@link MemberRepository} to use
     */
    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // Autentikacija
    /**
     * Finds a member by username.
     *
     * @param username the username of the member
     * @return the found member
     */
    public Member findMemberByUsername(String username) {
        return memberRepository.findByUsername(username)
                .orElseThrow(() -> new LibraryException("Member not found"));
    }

    // Member može vidjeti svoje podatke
    /**
     * Finds a member by ID.
     *
     * @param id the ID of the member
     * @return the found member
     */
    public Member findMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new LibraryException("Member not found"));
    }

    /**
     * Registers a new member.
     *
     * @param member the member to register
     * @return the registered member
     */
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

    /**
     * Retrieves all members.
     *
     * @return the list of all members
     */
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    /**
     * Deletes a member by ID.
     *
     * @param memberId the ID of the member
     */
    public void deleteMember(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found"));
        memberRepository.delete(member);
    }
}