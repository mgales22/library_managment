package hr.library.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

//Entity Manager Factory
/**
 * Utility class for managing JPA EntityManager and EntityManagerFactory.
 */
public class JPAUtil {
    private static EntityManagerFactory emf;

    /**
     * Gets the EntityManager.
     *
     * @return the EntityManager
     */
    public static EntityManager getEntityManager() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory("libraryPU");
        }
        return emf.createEntityManager();
    }

    /**
     * Closes the EntityManagerFactory.
     */
    public static void closeEntityManagerFactory() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }

}