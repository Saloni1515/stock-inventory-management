package com.example.inm.repository;

import com.example.inm.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email and password (for login)
    Optional<User> findByEmailAndPassword(String email, String password);

    // Find user by email only
    Optional<User> findByEmail(String email);

    // Check if email exists
    boolean existsByEmail(String email);

    // Find all users by role
    List<User> findByRole(String role);

    // Find active users
    List<User> findByIsActiveTrue();

    // Custom login query
    @Query("SELECT u FROM User u WHERE u.email = :email AND u.password = :password AND u.isActive = true")
    Optional<User> login(@Param("email") String email, @Param("password") String password);
}