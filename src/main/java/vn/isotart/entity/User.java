package vn.isotart.entity;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "Users")
@NamedQueries({
    @NamedQuery(name = "User.findAll", query = "SELECT u FROM User u"),
    @NamedQuery(name = "User.findByUsername", query = "SELECT u FROM User u WHERE u.username = :username"),
    @NamedQuery(name = "User.findByEmail", query = "SELECT u FROM User u WHERE u.email = :email"),
    @NamedQuery(name = "User.findByAdmin", query = "SELECT u FROM User u WHERE u.admin = :admin")
})
public class User {
    @Id
    @Column(name = "Username", length = 50)
    private String username;
    
    @Column(name = "Password", nullable = false, length = 255)
    private String password;
    
    @Column(name = "Phone", length = 20)
    private String phone;
    
    @Column(name = "Fullname", length = 100)
    private String fullname;
    
    @Column(name = "Email", length = 100)
    private String email;
    
    @Column(name = "Admin")
    private Boolean admin = false;
    
    @Column(name = "Active")
    private Boolean active = true;
    
    @Column(name = "Images", length = 255)
    private String images;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_date", insertable = false, updatable = false)
    private Date createdDate;
    
    // One-to-Many: Một user có nhiều category
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Category> categories;
    
    // Constructors
    public User() {}
    
    public User(String username, String password, String fullname, String email) {
        this.username = username;
        this.password = password;
        this.fullname = fullname;
        this.email = email;
    }
    
    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public Boolean getAdmin() { return admin; }
    public void setAdmin(Boolean admin) { this.admin = admin; }
    
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    
    public String getImages() { return images; }
    public void setImages(String images) { this.images = images; }
    
    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }
    
    public List<Category> getCategories() { return categories; }
    public void setCategories(List<Category> categories) { this.categories = categories; }
    
    // Utility methods
    public boolean isAdmin() {
        return Boolean.TRUE.equals(admin);
    }
    
    public boolean isActive() {
        return Boolean.TRUE.equals(active);
    }
    
    @Override
    public String toString() {
        return "User{username='" + username + "', fullname='" + fullname + "', email='" + email + "'}";
    }
}