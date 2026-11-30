package com.taskflow.user.repository;

import com.taskflow.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Здесь можно добавлять кастомные методы поиска, например:
    // Optional<User> findByEmail(String email);
}