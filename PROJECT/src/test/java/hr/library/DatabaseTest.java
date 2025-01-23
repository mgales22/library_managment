package hr.library;

import hr.library.util.JPAUtil;

import jakarta.persistence.EntityManager;

public class DatabaseTest {
    public static void main(String[] args) {
        EntityManager entityManager = JPAUtil.getEntityManager();

        // Test povezivanja
        if (entityManager.isOpen()) {
            System.out.println("Connected to the database!");
        } else {
            System.out.println("Failed to connect to the database.");
        }

        // Zatvaranje EntityManager-a
        entityManager.close();
    }
}
