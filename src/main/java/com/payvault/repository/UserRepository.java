package com.payvault.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.payvault.entity.User;

public interface UserRepository extends JpaRepository<User, UUID> {

	boolean existsByEmailId(String emailId);

	Optional<User> findByEmailId(String emailId);

}
