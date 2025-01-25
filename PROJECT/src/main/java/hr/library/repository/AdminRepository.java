package hr.library.repository;

import hr.library.model.Admin;
import java.util.List;
import java.util.Optional;

/**
 * Repository for managing {@link Admin} entities.
 */
public interface AdminRepository {
    Admin save(Admin admin);
    Optional<Admin> findById(Long id);
    Optional<Admin> findByUsername(String username);
    List<Admin> findAll();
    void delete(Admin admin);
}