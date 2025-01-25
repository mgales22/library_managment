package hr.library.repository;

import hr.library.model.Member;
import hr.library.model.enums.MemberStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;
/**
 * JPA implementation of the {@link MemberRepository} interface.
 */
public class MemberRepositoryImpl implements MemberRepository {

    private final EntityManager em;

    /**
     * Instantiates a new {@link MemberRepositoryImpl} object.
     *
     * @param em the {@link EntityManager} to use
     */
    public MemberRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    /**
     * Persists the given {@link Member} entity.
     *
     * @param member the entity to save
     * @return the saved entity
     */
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

    /**
     * Finds a {@link Member} entity with the given ID.
     *
     * @param id the ID of the entity to find
     * @return an {@link Optional} containing the entity, or an empty {@link Optional} if not found
     */
    @Override
    public Optional<Member> findById(Long id) {
        return Optional.ofNullable(em.find(Member.class, id));
    }

    /**
     * Finds a {@link Member} entity with the given member number.
     *
     * @param memberNumber the member number of the entity to find
     * @return an {@link Optional} containing the entity, or an empty {@link Optional} if not found
     */
    @Override
    public Optional<Member> findByMemberNumber(String memberNumber) {
        TypedQuery<Member> query = em.createQuery(
                "SELECT m FROM Member m WHERE m.memberNumber = :memberNumber", Member.class);
        query.setParameter("memberNumber", memberNumber);
        return query.getResultStream().findFirst();
    }

    /**
     * Finds a {@link Member} entity with the given username.
     *
     * @param username the username of the entity to find
     * @return an {@link Optional} containing the entity, or an empty {@link Optional} if not found
     */
    @Override
    public Optional<Member> findByUsername(String username) {
        TypedQuery<Member> query = em.createQuery(
                "SELECT m FROM Member m WHERE m.username = :username", Member.class);
        query.setParameter("username", username);
        return query.getResultStream().findFirst();
    }

    /**
     * Finds all {@link Member} entities with the given status.
     *
     * @param status the status of the entities to find
     * @return a list of entities with the given status
     */
    @Override
    public List<Member> findByStatus(MemberStatus status) {
        TypedQuery<Member> query = em.createQuery(
                "SELECT m FROM Member m WHERE m.status = :status", Member.class);
        query.setParameter("status", status);
        return query.getResultList();
    }

    /**
     * Returns a list of all {@link Member} entities.
     *
     * @return a list of all entities
     */
    @Override
    public List<Member> findAll() {
        return em.createQuery("SELECT m FROM Member m", Member.class)
                .getResultList();
    }

    /**
     * Deletes the given {@link Member} entity.
     *
     * @param member the entity to delete
     */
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