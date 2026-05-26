package com.example.vehicule.repository;

import com.example.vehicule.modele.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDAO extends JpaRepository<User,Integer> {
    public User findByEmail(String email);
}
