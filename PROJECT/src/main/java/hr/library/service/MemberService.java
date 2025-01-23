package hr.library.service;

import hr.library.exception.LibraryException;
import hr.library.exception.MemberNotFoundException;
import hr.library.model.Member;
import hr.library.model.enums.MemberStatus;
import hr.library.repository.MemberRepository;
import java.util.List;

//Upravljanje članovima knjižnice
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member registerMember(Member member) {
        try {
            if (memberRepository.findByUsername(member.getUsername()).isPresent()) {
                throw new LibraryException("Username already exists");
            }
            if (memberRepository.findByMemberNumber(member.getMemberNumber()).isPresent()) {
                throw new LibraryException("Member number already exists");
            }
            return memberRepository.save(member);
        } catch (Exception e) {
            if (e instanceof LibraryException) {
                throw e;
            }
            throw new LibraryException("Failed to register member: " + e.getMessage());
        }
    }

    public Member findMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("Member not found with ID: " + id));
    }

    public Member findMemberByNumber(String memberNumber) {
        return memberRepository.findByMemberNumber(memberNumber)
                .orElseThrow(() -> new MemberNotFoundException("Member not found with number: " + memberNumber));
    }

    public Member findMemberByUsername(String username) {
        return memberRepository.findByUsername(username)
                .orElseThrow(() -> new MemberNotFoundException("Member not found with username: " + username));
    }

    public void suspendMember(Long memberId) {
        try {
            Member member = findMemberById(memberId);
            member.setStatus(MemberStatus.SUSPENDED);
            memberRepository.save(member);
        } catch (Exception e) {
            if (e instanceof LibraryException) {
                throw e;
            }
            throw new LibraryException("Failed to suspend member: " + e.getMessage());
        }
    }

    public void activateMember(Long memberId) {
        try {
            Member member = findMemberById(memberId);
            member.setStatus(MemberStatus.ACTIVE);
            memberRepository.save(member);
        } catch (Exception e) {
            if (e instanceof LibraryException) {
                throw e;
            }
            throw new LibraryException("Failed to activate member: " + e.getMessage());
        }
    }

    public List<Member> findMembersWithOverdueLoans() {
        try {
            return memberRepository.findAll().stream()
                    .filter(Member::hasOverdueLoans)
                    .toList();
        } catch (Exception e) {
            throw new LibraryException("Failed to find members with overdue loans: " + e.getMessage());
        }
    }

    public List<Member> findByStatus(MemberStatus status) {
        try {
            return memberRepository.findByStatus(status);
        } catch (Exception e) {
            throw new LibraryException("Failed to find members by status: " + e.getMessage());
        }
    }

    public List<Member> findAll() {
        try {
            return memberRepository.findAll();
        } catch (Exception e) {
            throw new LibraryException("Failed to retrieve all members: " + e.getMessage());
        }
    }
}