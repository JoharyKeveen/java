package com.tuto.fullstack_tuto.repository;

import com.tuto.fullstack_tuto.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
