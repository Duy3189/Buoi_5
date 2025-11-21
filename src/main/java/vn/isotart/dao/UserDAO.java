package vn.isotart.dao;

import vn.isotart.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

public class UserDAO {
    private EntityManager em;

    public UserDAO(EntityManager em) {
        this.em = em;
    }

    public User findById(String username) {
        return em.find(User.class, username);
    }

    public List<User> findAll() {
        return em.createNamedQuery("User.findAll", User.class).getResultList();
    }

    public Optional<User> findByEmail(String email) {
        try {
            User user = em.createNamedQuery("User.findByEmail", User.class)
                         .setParameter("email", email)
                         .getSingleResult();
            return Optional.of(user);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    public List<User> findAdmins() {
        return em.createNamedQuery("User.findByAdmin", User.class)
                .setParameter("admin", true)
                .getResultList();
    }

    public void create(User user) {
        em.persist(user);
    }

    public User update(User user) {
        return em.merge(user);
    }

    public void delete(String username) {
        User user = findById(username);
        if (user != null) {
            em.remove(user);
        }
    }

    public boolean existsByUsername(String username) {
        return findById(username) != null;
    }

    public boolean existsByEmail(String email) {
        return findByEmail(email).isPresent();
    }
}