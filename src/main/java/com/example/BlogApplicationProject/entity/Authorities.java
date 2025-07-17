package com.example.BlogApplicationProject.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "authorities")
public class Authorities {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "user_role")
    private String role;

    @JsonIgnore
    @OneToMany(mappedBy = "authority")
    private List<User> userRole;

    public Authorities() {
    }

    public Authorities(String role) {
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<User> getUserRole() {
        return userRole;
    }

    public void setUserRole(List<User> userRole) {
        this.userRole = userRole;
    }

    @Override
    public String toString() {
        return "Authorities{" +
                "id=" + id +
                ", role='" + role + '\'' +
                ", userRole=" + userRole +
                '}';
    }
}
