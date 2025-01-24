package hr.library.service;

import hr.library.exception.LibraryException;
import hr.library.model.Member;
import hr.library.repository.MemberRepository;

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
        if (memberRepository.findByUsername(member.getUsername()).isPresent()) {
            throw new LibraryException("Username already exists");
        }
        return memberRepository.save(member);
    }
}