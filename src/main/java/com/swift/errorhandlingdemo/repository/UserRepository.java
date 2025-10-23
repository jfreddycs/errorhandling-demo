package com.swift.errorhandlingdemo.repository;

import com.swift.errorhandlingdemo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);

    @Query("SELECT u.balance FROM User u WHERE u.id = :userId")
    Optional<BigDecimal> findBalanceById(@Param("userId") Long userId);
}
