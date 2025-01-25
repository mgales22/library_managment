package hr.library.service;

import hr.library.model.Admin;
import hr.library.model.Member;
import hr.library.model.User;

// Fasada za autentikaciju korisnika
public class AuthenticationService {
    private final AdminService adminService;
    private final MemberService memberService;

    public AuthenticationService(AdminService adminService, MemberService memberService) {
        this.adminService = adminService;
        this.memberService = memberService;
    }

    public Member registerMember(Member member) {
        return memberService.registerMember(member);
    }

    public boolean authenticateUser(String username, String password) {
        try {
            Member member = memberService.findMemberByUsername(username);
            return member.getPassword().equals(password);
        } catch (Exception e) {
            try {
                Admin admin = adminService.findAdminByUsername(username);
                return admin.getPassword().equals(password);
            } catch (Exception ex) {
                return false;
            }
        }
    }
    public User getUser(String username) {
        try {
            return memberService.findMemberByUsername(username);
        } catch (Exception e) {
            return adminService.findAdminByUsername(username);
        }
    }

    public MemberService getMemberService() {
        return memberService;
    }
}
