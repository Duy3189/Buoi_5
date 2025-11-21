package vn.isotart.dao;

import vn.isotart.entity.Video;
import vn.isotart.entity.Category;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class VideoDAO {
    private EntityManager em;

    public VideoDAO(EntityManager em) { 
        this.em = em; 
    }

    public List<Video> findAll() {
        return em.createNamedQuery("Video.findAll", Video.class).getResultList();
    }

    public List<Video> findActive() {
        return em.createNamedQuery("Video.findActive", Video.class).getResultList();
    }

    public Video findById(Integer id) {
        return em.find(Video.class, id);
    }

    public List<Video> findByTitle(String title) {
        return em.createNamedQuery("Video.findByTitle", Video.class)
                .setParameter("title", "%" + title.toLowerCase() + "%")
                .getResultList();
    }

    public List<Video> findByCategory(Integer categoryId) {
        return em.createNamedQuery("Video.findByCategory", Video.class)
                .setParameter("categoryId", categoryId)
                .getResultList();
    }

    public List<Video> search(String keyword) {
        return em.createNamedQuery("Video.search", Video.class)
                .setParameter("keyword", "%" + keyword.toLowerCase() + "%")
                .getResultList();
    }

    public List<Video> findPopular(int limit) {
        return em.createQuery("SELECT v FROM Video v WHERE v.active = true ORDER BY v.views DESC", Video.class)
                .setMaxResults(limit)
                .getResultList();
    }

    public void create(Video video) {
        em.persist(video);
    }

    public Video update(Video video) {
        return em.merge(video);
    }

    public void delete(Integer id) {
        Video video = findById(id);
        if (video != null) {
            em.remove(video);
        }
    }

    public void incrementViews(Integer videoId) {
        Video video = findById(videoId);
        if (video != null) {
            video.incrementViews();
            em.merge(video);
        }
    }
}