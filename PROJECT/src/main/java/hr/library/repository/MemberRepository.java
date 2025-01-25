package hr.library.repository;

import hr.library.model.Member;
import hr.library.model.enums.MemberStatus;

import java.util.List;
import java.util.Optional;
/**
 * Repository for managing {@link Member} entities.
 */
public interface MemberRepository {
    Member save(Member member);
    Optional<Member> findById(Long id);
    Optional<Member> findByMemberNumber(String memberNumber);
    Optional<Member> findByUsername(String username);
    List<Member> findByStatus(MemberStatus status);
    List<Member> findAll();
    void delete(Member member);
}