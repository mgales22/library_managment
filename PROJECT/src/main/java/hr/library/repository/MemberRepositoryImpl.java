package hr.library.repository;

import hr.library.model.Member;
import hr.library.model.enums.MemberStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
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
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            if (member.getId() == null) {
                em.persist(member); // Sprema novog korisnika
            } else {
                em.merge(member); // Ažurira postojećeg korisnika
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback(); // Povrat na staro stanje
            }
            throw new RuntimeException("Failed to save member: " + e.getMessage());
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
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.remove(em.contains(member) ? member : em.merge(member));
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        }
    }
}