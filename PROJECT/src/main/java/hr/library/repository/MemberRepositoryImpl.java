package hr.library.repository;

import hr.library.model.Member;
import hr.library.model.enums.MemberStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

public class MemberRepositoryImpl implements MemberRepository {

    private final EntityManager em;

    public MemberRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public Member save(Member member) {
        if (member.getId() == null) {
            em.persist(member);
        } else {
            member = em.merge(member);
        }
        return member;
    }


    @Override
    public Optional<Member> findById(Long id) {
        return Optional.ofNullable(em.find(Member.class, id));
    }

    @Override
    public Optional<Member> findByMemberNumber(String memberNumber) {
        TypedQuery<Member> query = em.createQuery(
                "SELECT m FROM Member m WHERE m.memberNumber = :memberNumber", Member.class);
        query.setParameter("memberNumber", memberNumber);
        return query.getResultStream().findFirst();
    }

    @Override
    public Optional<Member> findByUsername(String username) {
        TypedQuery<Member> query = em.createQuery(
                "SELECT m FROM Member m WHERE m.username = :username", Member.class);
        query.setParameter("username", username);
        return query.getResultStream().findFirst();
    }

    @Override
    public List<Member> findByStatus(MemberStatus status) {
        TypedQuery<Member> query = em.createQuery(
                "SELECT m FROM Member m WHERE m.status = :status", Member.class);
        query.setParameter("status", status);
        return query.getResultList();
    }

    @Override
    public List<Member> findAll() {
        return em.createQuery("SELECT m FROM Member m", Member.class)
                .getResultList();
    }

    @Override
    public void delete(Member member) {
        em.remove(em.contains(member) ? member : em.merge(member));
    }

}