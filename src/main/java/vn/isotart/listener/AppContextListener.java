package vn.isotart.listener;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import vn.isotart.util.JPAUtil;

@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Application Context Initialized");
        // Initialize JPA if needed
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Application Context Destroyed");
        // Shutdown JPA
        JPAUtil.shutdown();
    }
}


