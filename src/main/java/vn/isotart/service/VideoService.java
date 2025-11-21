package vn.isotart.service;

import vn.isotart.dao.VideoDAO;
import vn.isotart.entity.Video;
import vn.isotart.util.JPAUtil;

import jakarta.persistence.*;
import jakarta.servlet.ServletContext;
import java.util.List;

public class VideoService {
    private final ServletContext ctx;

    public VideoService(ServletContext ctx) {
        this.ctx = ctx;
    }

    public List<Video> findAll() {
        EntityManager em = JPAUtil.getEntityManager(ctx);
        VideoDAO dao = new VideoDAO(em);
        List<Video> result = dao.findAll();
        em.close();
        return result;
    }

    public Video findById(int id) {
        EntityManager em = JPAUtil.getEntityManager(ctx);
        VideoDAO dao = new VideoDAO(em);
        Video video = dao.findById(id);
        em.close();
        return video;
    }

    public List<Video> search(String keyword) {
        EntityManager em = JPAUtil.getEntityManager(ctx);
        VideoDAO dao = new VideoDAO(em);
        List<Video> result;

        if (keyword == null || keyword.isBlank())
            result = dao.findAll();
        else
            result = dao.search(keyword);

        em.close();
        return result;
    }

    public void save(Video video) {
        EntityManager em = JPAUtil.getEntityManager(ctx);
        EntityTransaction tx = em.getTransaction();
        VideoDAO dao = new VideoDAO(em);

        try {
            tx.begin();
            if (video.getVideoId() == null)
                dao.create(video);
            else
                dao.update(video);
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
            VideoDAO dao = new VideoDAO(em);
            dao.delete(id);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
