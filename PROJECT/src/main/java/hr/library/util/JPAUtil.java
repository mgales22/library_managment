package hr.library.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

//Entity Manager Factory
public class JPAUtil {
    private static final EntityManagerFactory emf = Persistence
            .createEntityManagerFactory("libraryPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void closeEntityManagerFactory() {
        emf.close();
    }
}