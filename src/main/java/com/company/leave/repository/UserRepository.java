package com.company.leave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.company.leave.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
