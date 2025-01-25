package hr.library.service;

import hr.library.model.Admin;
import hr.library.model.Member;
import hr.library.model.User;

// Fasada za autentikaciju korisnika
/**
 * The facade for authenticating users.
 */
public class AuthenticationService {
    private final AdminService adminService;
    private final MemberService memberService;

    /**
     * Instantiates a new {@link AuthenticationService} object.
     *
     * @param adminService the {@link AdminService} to use
     * @param memberService the {@link MemberService} to use
     */
    public AuthenticationService(AdminService adminService, MemberService memberService) {
        this.adminService = adminService;
        this.memberService = memberService;
    }

    /**
     * Registers a new member.
     *
     * @param member the member to register
     * @return the registered member
     */
    public Member registerMember(Member member) {
        return memberService.registerMember(member);
    }

    /**
     * Authenticates a user.
     *
     * @param username the username of the user
     * @param password the password of the user
     * @return true if the user is authenticated, false otherwise
     */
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
    /**
     * Retrieves a user by username.
     *
     * @param username the username of the user
     * @return the user if found, null otherwise
     */
    public User getUser(String username) {
        try {
            return memberService.findMemberByUsername(username);
        } catch (Exception e) {
            return adminService.findAdminByUsername(username);
        }
    }

    /**
     * Gets the member service.
     *
     * @return the member service
     */
    public MemberService getMemberService() {
        return memberService;
    }
}
