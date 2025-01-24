package hr.library.service;

import hr.library.exception.LibraryException;
import hr.library.model.Admin;
import hr.library.model.Member;
import hr.library.model.enums.MemberStatus;
import hr.library.repository.AdminRepository;
import hr.library.repository.MemberRepository;
import java.util.List;

public class AdminService {
    private final AdminRepository adminRepository;
    private final MemberRepository memberRepository;

    public AdminService(AdminRepository adminRepository, MemberRepository memberRepository) {
        this.adminRepository = adminRepository;
        this.memberRepository = memberRepository;
    }

    // Admin authentication
    public Admin findAdminByUsername(String username) {
        return adminRepository.findByUsername(username)
                .orElseThrow(() -> new LibraryException("Admin not found"));
    }

    // Member management
    public Member registerMember(Member member) {
        if (memberRepository.findByUsername(member.getUsername()).isPresent()) {
            throw new LibraryException("Username already exists");
        }
        return memberRepository.save(member);
    }

    public void suspendMember(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new LibraryException("Member not found"));
        member.setStatus(MemberStatus.SUSPENDED);
        memberRepository.save(member);
    }

    public void activateMember(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new LibraryException("Member not found"));
        member.setStatus(MemberStatus.ACTIVE);
        memberRepository.save(member);
    }

    public void deleteMember(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new LibraryException("Member not found"));
        memberRepository.delete(member);
    }

    // Member queries
    public List<Member> findAllMembers() {
        return memberRepository.findAll();
    }

    public List<Member> findMembersByStatus(MemberStatus status) {
        return memberRepository.findByStatus(status);
    }

    public Member findMemberByNumber(String memberNumber) {
        return memberRepository.findByMemberNumber(memberNumber)
                .orElseThrow(() -> new LibraryException("Member not found"));
    }

    public List<Member> findMembersWithOverdueLoans() {
        return memberRepository.findAll().stream()
                .filter(Member::hasOverdueLoans)
                .toList();
    }
}