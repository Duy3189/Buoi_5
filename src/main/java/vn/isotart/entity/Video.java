package vn.isotart.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Videos")
@NamedQueries({
    @NamedQuery(name = "Video.findAll", query = "SELECT v FROM Video v"),
    @NamedQuery(name = "Video.findActive", query = "SELECT v FROM Video v WHERE v.active = true"),
    @NamedQuery(name = "Video.findByTitle", query = "SELECT v FROM Video v WHERE LOWER(v.title) LIKE LOWER(:title)"),
    @NamedQuery(name = "Video.findByCategory", query = "SELECT v FROM Video v WHERE v.category.categoryId = :categoryId"),
    @NamedQuery(name = "Video.search", query = "SELECT v FROM Video v WHERE LOWER(v.title) LIKE LOWER(:keyword) OR LOWER(v.description) LIKE LOWER(:keyword)")
})
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "VideoId")
    private Integer videoId;
    
    @Column(name = "Title", nullable = false, length = 200)
    private String title;
    
    @Column(name = "Poster", length = 255)
    private String poster;
    
    @Column(name = "Views")
    private Integer views = 0;
    
    @Lob
    @Column(name = "Description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "Active")
    private Boolean active = true;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_date", insertable = false, updatable = false)
    private Date createdDate;
    
    // Many-to-One: Nhiều video thuộc về một category
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CategoryId")
    private Category category;
    
    // Constructors
    public Video() {}
    
    public Video(String title, String description) {
        this.title = title;
        this.description = description;
    }
    
    public Video(String title, String description, Category category) {
        this.title = title;
        this.description = description;
        this.category = category;
    }
    
    // Getters and Setters
    public Integer getVideoId() { return videoId; }
    public void setVideoId(Integer videoId) { this.videoId = videoId; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getPoster() { return poster; }
    public void setPoster(String poster) { this.poster = poster; }
    
    public Integer getViews() { return views; }
    public void setViews(Integer views) { this.views = views; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    
    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }
    
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    
    // Utility methods
    public boolean isActive() {
        return Boolean.TRUE.equals(active);
    }
    
    public void incrementViews() {
        this.views = (this.views == null) ? 1 : this.views + 1;
    }
    
    public String getShortDescription() {
        if (description == null) return "";
        return description.length() > 100 ? description.substring(0, 100) + "..." : description;
    }
    
    @Override
    public String toString() {
        return "Video{id=" + videoId + ", title='" + title + "', views=" + views + "}";
    }
}