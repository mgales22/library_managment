package hr.library.repository;

import hr.library.model.Admin;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

public class AdminRepositoryImpl implements AdminRepository {

    private final EntityManager em;

    public AdminRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public Admin save(Admin admin) {
        if (admin.getId() == null) {
            em.persist(admin);
        } else {
            admin = em.merge(admin);
        }
        return admin;
    }

    @Override
    public Optional<Admin> findById(Long id) {
        return Optional.ofNullable(em.find(Admin.class, id));
    }

    @Override
    public Optional<Admin> findByUsername(String username) {
        TypedQuery<Admin> query = em.createQuery(
                "SELECT a FROM Admin a WHERE a.username = :username", Admin.class);
        query.setParameter("username", username);
        return query.getResultStream().findFirst();
    }

    @Override
    public List<Admin> findAll() {
        return em.createQuery("SELECT a FROM Admin a", Admin.class)
                .getResultList();
    }

    @Override
    public void delete(Admin admin) {
        em.remove(em.contains(admin) ? admin : em.merge(admin));
    }
}