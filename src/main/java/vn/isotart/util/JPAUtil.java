package vn.isotart.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletContext;
import java.util.logging.Level;
import java.util.logging.Logger;

public class JPAUtil {
    private static final String PERSISTENCE_UNIT_NAME = "videowebPU";
    private static EntityManagerFactory factory;
    private static final Logger logger = Logger.getLogger(JPAUtil.class.getName());

    public static EntityManager getEntityManager(ServletContext ctx) {
        if (factory == null || !factory.isOpen()) {
            try {
                factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
                logger.info("✅ EntityManagerFactory created successfully for: " + PERSISTENCE_UNIT_NAME);
            } catch (Exception e) {
                logger.log(Level.SEVERE, "❌ Failed to create EntityManagerFactory", e);
                throw new RuntimeException("Could not create EntityManagerFactory", e);
            }
        }
        return factory.createEntityManager();
    }

    public static void shutdown() {
        if (factory != null && factory.isOpen()) {
            factory.close();
            logger.info("🔴 EntityManagerFactory closed");
        }
    }
    
    // Test connection
    public static boolean testConnection() {
        try (EntityManager em = factory.createEntityManager()) {
            return em.createNativeQuery("SELECT 1").getSingleResult() != null;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "❌ Database connection test failed", e);
            return false;
        }
    }
}