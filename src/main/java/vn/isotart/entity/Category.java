package vn.isotart.entity;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "Category")
@NamedQueries({
    @NamedQuery(name = "Category.findAll", query = "SELECT c FROM Category c"),
    @NamedQuery(name = "Category.findActive", query = "SELECT c FROM Category c WHERE c.status = true"),
    @NamedQuery(name = "Category.findByCode", query = "SELECT c FROM Category c WHERE c.categorycode = :code")
})
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CategoryId")
    private Integer categoryId;
    
    @Column(name = "Categoryname", nullable = false, length = 100)
    private String categoryname;
    
    @Column(name = "Categorycode", length = 50, unique = true)
    private String categorycode;
    
    @Column(name = "Images", length = 255)
    private String images;
    
    @Column(name = "Status")
    private Boolean status = true;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_date", insertable = false, updatable = false)
    private Date createdDate;
    
    // Many-to-One: Nhiều category thuộc về một user
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "username")
    private User user;
    
    // One-to-Many: Một category có nhiều video
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Video> videos;
    
    // Constructors
    public Category() {}
    
    public Category(String categoryname, String categorycode) {
        this.categoryname = categoryname;
        this.categorycode = categorycode;
    }
    
    public Category(String categoryname, String categorycode, User user) {
        this.categoryname = categoryname;
        this.categorycode = categorycode;
        this.user = user;
    }
    
    // Getters and Setters
    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
    
    public String getCategoryname() { return categoryname; }
    public void setCategoryname(String categoryname) { this.categoryname = categoryname; }
    
    public String getCategorycode() { return categorycode; }
    public void setCategorycode(String categorycode) { this.categorycode = categorycode; }
    
    public String getImages() { return images; }
    public void setImages(String images) { this.images = images; }
    
    public Boolean getStatus() { return status; }
    public void setStatus(Boolean status) { this.status = status; }
    
    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public List<Video> getVideos() { return videos; }
    public void setVideos(List<Video> videos) { this.videos = videos; }
    
    // Utility methods
    public boolean isActive() {
        return Boolean.TRUE.equals(status);
    }
    
    public int getVideoCount() {
        return videos != null ? videos.size() : 0;
    }
    
    @Override
    public String toString() {
        return "Category{id=" + categoryId + ", name='" + categoryname + "', code='" + categorycode + "'}";
    }
}