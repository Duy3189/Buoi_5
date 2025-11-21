package vn.isotart.dao;

import vn.isotart.entity.Category;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CategoryDAO {
    private EntityManager em;

    public CategoryDAO(EntityManager em) { this.em = em; }

    public List<Category> findAll() {
        return em.createQuery("SELECT c FROM Category c", Category.class).getResultList();
    }

    public Category findById(int id) {
        return em.find(Category.class, id);
    }

    public void create(Category c) { em.persist(c); }

    public void update(Category c) { em.merge(c); }

    public void delete(Category c) { em.remove(c); }
}
