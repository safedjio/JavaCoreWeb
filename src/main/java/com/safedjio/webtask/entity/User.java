package com.safedjio.webtask.entity;
import java.time.LocalDateTime;

public class User extends AbstractEntity {
    private String username;
    private String email;
    private String password;
    private LocalDateTime createdAt;

    public User() {}
    public User(int id, String username, String email, String password) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
    }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    @Override public String toString() {
        return "User{id=" + id + ", username='" + username + "}";
    }
}
