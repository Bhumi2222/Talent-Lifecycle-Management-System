package com.interview.repository;

import com.interview.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, UUID> {
    
    @Query(value = "SELECT COUNT(*) FROM users WHERE is_deleted = false", nativeQuery = true)
    long countByIsDeletedFalse();
    
    @Query(value = "SELECT EXISTS(SELECT 1 FROM users WHERE email = :email AND is_deleted = false)", nativeQuery = true)
    Boolean existsByEmail(@Param("email") String email);
    
    @Query(value = "SELECT * FROM users WHERE email = :email AND is_active = true AND is_deleted = false LIMIT 1", nativeQuery = true)
    Optional<UserEntity> findByEmailAndActive(@Param("email") String email);
    
    @Query(value = "SELECT * FROM users WHERE id = :id AND is_active = true AND is_deleted = false LIMIT 1", nativeQuery = true)
    Optional<UserEntity> findByIdAndActive(@Param("id") UUID id);
}

