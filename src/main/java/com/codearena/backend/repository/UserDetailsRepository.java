package com.codearena.backend.repository;

import com.codearena.backend.entity.User;
import com.codearena.backend.entity.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserDetailsRepository extends JpaRepository<UserDetails,String> {
    Optional<UserDetails> findByUserId(String id);
}
