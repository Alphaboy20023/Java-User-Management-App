package app.models;

import jakarta.persistence.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Entity
@Table(name = "users")

public class User {
    private static final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
     
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment id
    private Long id;

    // email
    @Column(nullable = false, unique = true) // like django not null field
    private String email;

    // password
    @Column(nullable = false)
    private String password;

    // username
    @Column(nullable = false)
    private String username;

    // choices
    public enum Role {
        ADMIN,
        USER,
        MODERATOR,
        SUPERUSER
    }

    // roles
    @Enumerated(EnumType.STRING)
    private Role role = Role.USER;

    // isActive?
    @Column(nullable = false)
    private boolean isActive = true;

    // Default constructor:
    public User() {
    }


    public User(String email, String password, String username) {
        this.email = email;
        setPassword(password);
        this.username = username;
    }

    // Getters and Setters: allows reading and modifying of fields
    public long getId() {return id;}

    public String getEmail() { return email; }
    // from User Instance created
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }

    // from user Instance created
    public void setPassword(String password) { this.password = passwordEncoder.encode(password); }

    public String getUsername() {return username;}

    // from user Instance created
    public void setUsername(String username) { this.username = username; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }


}
