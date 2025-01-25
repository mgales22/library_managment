package hr.library.repository;

import hr.library.model.Admin;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;
/**
 * JPA implementation of the {@link AdminRepository} interface.
 */
public class AdminRepositoryImpl implements AdminRepository {

    private final EntityManager em;

    /**
     * Instantiates a new {@link AdminRepositoryImpl} object.
     *
     * @param em the {@link EntityManager} to use
     */
    public AdminRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    /**
     * Persists the given {@link Admin} entity.
     *
     * @param admin the entity to save
     * @return the saved entity
     */
    @Override
    public Admin save(Admin admin) {
        if (admin.getId() == null) {
            em.persist(admin);
        } else {
            admin = em.merge(admin);
        }
        return admin;
    }

    /**
     * Finds an {@link Admin} entity with the given ID.
     *
     * @param id the ID of the entity to find
     * @return an {@link Optional} containing the entity, or an empty {@link Optional} if not found
     */
    @Override
    public Optional<Admin> findById(Long id) {
        return Optional.ofNullable(em.find(Admin.class, id));
    }

    /**
     * Finds an {@link Admin} entity with the given username.
     *
     * @param username the username of the entity to find
     * @return an {@link Optional} containing the entity, or an empty {@link Optional} if not found
     */
    @Override
    public Optional<Admin> findByUsername(String username) {
        TypedQuery<Admin> query = em.createQuery(
                "SELECT a FROM Admin a WHERE a.username = :username", Admin.class);
        query.setParameter("username", username);
        return query.getResultStream().findFirst();
    }

    /**
     * Returns a list of all {@link Admin} entities.
     *
     * @return a list of all entities
     */
    @Override
    public List<Admin> findAll() {
        return em.createQuery("SELECT a FROM Admin a", Admin.class)
                .getResultList();
    }

    /**
     * Deletes the given {@link Admin} entity.
     *
     * @param admin the entity to delete
     */
    @Override
    public void delete(Admin admin) {
        em.remove(em.contains(admin) ? admin : em.merge(admin));
    }
}