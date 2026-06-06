package com.example.demo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.Collections;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;
    
    @Column(name = "last_dashboard_visit")
    private LocalDateTime lastDashboardVisit;
    
    @Column(nullable = true)
    private String course; // e.g., B.Tech, BBA

    @Column(nullable = true)
    private String year; // e.g., 1st Year, 2nd Year


    @Column(nullable = false)
    private String role = "STUDENT"; 

    public Collection<? extends GrantedAuthority> getAuthorities() {
    	return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role.toUpperCase()));

    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return id != null && id.equals(user.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
    


    // Getters and Setters
    public Long getId() { return id; }
    public LocalDateTime getLastDashboardVisit() {
        return lastDashboardVisit;
    }

    public void setLastDashboardVisit(LocalDateTime lastDashboardVisit) {
        this.lastDashboardVisit = lastDashboardVisit;
    }

    public void setId(Long id) { this.id = id; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}