package vn.isotart.service;

import vn.isotart.dao.CategoryDAO;
import vn.isotart.entity.Category;
import vn.isotart.entity.User;
import vn.isotart.util.JPAUtil;
import jakarta.persistence.*;

import jakarta.servlet.ServletContext;
import java.util.List;

public class CategoryService {
    private final ServletContext ctx;

    public CategoryService(ServletContext ctx) {
        this.ctx = ctx;
    }

    public List<Category> findAll() {
        EntityManager em = JPAUtil.getEntityManager(ctx);
        List<Category> list = new CategoryDAO(em).findAll();
        em.close();
        return list;
    }

    public Category findById(int id) {
        EntityManager em = JPAUtil.getEntityManager(ctx);
        Category category = new CategoryDAO(em).findById(id);
        em.close();
        return category;
    }

    public void save(Category category, User owner) {
        EntityManager em = JPAUtil.getEntityManager(ctx);
        EntityTransaction tx = em.getTransaction();
        CategoryDAO dao = new CategoryDAO(em);

        try {
            tx.begin();
            category.setUser(owner);
            if (category.getCategoryId() == null)
                dao.create(category);
            else
                dao.update(category);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void delete(int id) {
        EntityManager em = JPAUtil.getEntityManager(ctx);
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            CategoryDAO dao = new CategoryDAO(em);
            Category c = dao.findById(id);
            dao.delete(c);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
