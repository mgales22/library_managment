package hr.library.service;

import hr.library.exception.LibraryException;
import hr.library.model.Admin;
import hr.library.model.Member;
import hr.library.model.enums.MemberStatus;
import hr.library.repository.AdminRepository;
import hr.library.repository.MemberRepository;
import java.util.List;
/**
 * Service for managing admin operations.
 */
public class AdminService {
    private final AdminRepository adminRepository;
    private final MemberRepository memberRepository;

    /**
     * Instantiates a new {@link AdminService} object.
     *
     * @param adminRepository the {@link AdminRepository} to use
     * @param memberRepository the {@link MemberRepository} to use
     */
    public AdminService(AdminRepository adminRepository, MemberRepository memberRepository) {
        this.adminRepository = adminRepository;
        this.memberRepository = memberRepository;
    }

    /**
     * Find admin by username.
     *
     * @param username the username
     * @return the admin
     */
    public Admin findAdminByUsername(String username) {
        return adminRepository.findByUsername(username)
                .orElseThrow(() -> new LibraryException("Admin not found"));
    }

    /**
     * Registers a new admin.
     *
     * @param member the admin to register
     * @return the registered member.
     */
    public Member registerMember(Member member) {
        if (memberRepository.findByUsername(member.getUsername()).isPresent()) {
            throw new LibraryException("Username already exists");
        }
        return memberRepository.save(member);
    }

//    public void suspendMember(Long memberId) {
//        Member member = memberRepository.findById(memberId)
//                .orElseThrow(() -> new LibraryException("Member not found"));
//        member.setStatus(MemberStatus.SUSPENDED);
//        memberRepository.save(member);
//    }


    public void activateMember(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new LibraryException("Member not found"));
        member.setStatus(MemberStatus.ACTIVE);
        memberRepository.save(member);
    }

    /**
     * Deletes a member.
     *
     * @param memberId the ID of the member to delete
     */

    public void deleteMember(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new LibraryException("Member not found"));
        memberRepository.delete(member);
    }

    // Member queries
    /**
     * Find all members.
     *
     * @return the list of members
     */
    public List<Member> findAllMembers() {
        return memberRepository.findAll();
    }

    /**
     * Find members by status.
     *
     * @param status the status
     * @return the list of members
     */
    public List<Member> findMembersByStatus(MemberStatus status) {
        return memberRepository.findByStatus(status);
    }

    /**
     * Find member by number.
     *
     * @param memberNumber the member number
     * @return the member
     */
    public Member findMemberByNumber(String memberNumber) {
        return memberRepository.findByMemberNumber(memberNumber)
                .orElseThrow(() -> new LibraryException("Member not found"));
    }

    /**
     * Find member with overdue loans.
     *
     * @param member
     * @return the member
     */
    public List<Member> findMembersWithOverdueLoans() {
        return memberRepository.findAll().stream()
                .filter(Member::hasOverdueLoans)
                .toList();
    }

}