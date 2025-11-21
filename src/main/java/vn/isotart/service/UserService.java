package vn.isotart.service;

import vn.isotart.dao.UserDAO;
import vn.isotart.entity.User;
import vn.isotart.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.servlet.ServletContext;

public class UserService {
    private ServletContext ctx;

    public UserService(ServletContext ctx) {
        this.ctx = ctx;
    }

    public User updateProfile(String username, String fullname, String phone, String imagePath) {
        EntityManager em = JPAUtil.getEntityManager(ctx);
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            UserDAO dao = new UserDAO(em);
            User user = dao.findById(username);

            if (user != null) {
                user.setFullname(fullname);
                user.setPhone(phone);
                if (imagePath != null && !imagePath.trim().isEmpty()) {
                    user.setImages(imagePath);
                }
                user = dao.update(user);
            }

            tx.commit();
            return user;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Failed to update profile: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public User findByUsername(String username) {
        EntityManager em = JPAUtil.getEntityManager(ctx);
        try {
            UserDAO dao = new UserDAO(em);
            return dao.findById(username);
        } finally {
            em.close();
        }
    }

    public User login(String username, String password) {
        EntityManager em = JPAUtil.getEntityManager(ctx);
        try {
            UserDAO dao = new UserDAO(em);
            User user = dao.findById(username);
            if (user != null && user.getPassword().equals(password) && user.isActive()) {
                return user;
            }
            return null;
        } finally {
            em.close();
        }
    }
}