package com.payvault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.payvault.entity.PasswordResetToken;

@Repository
public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, String> {

	// find token when user clicks reset link
	PasswordResetToken findByToken(String token);

	// optional — cleanup old tokens of a user
	void deleteByUserEmail(String userEmail);
}
