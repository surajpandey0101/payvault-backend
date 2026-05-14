package com.payvault.repository;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.payvault.entity.RefreshToken;
import com.payvault.entity.User;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, UUID> {

	Optional<RefreshToken> findByToken(String token);

	// revoke all sessions for a user (logout from all devices)
	void deleteAllByUser(User user);

	// cleanup job — delete expired tokens nightly
	void deleteAllByExpiresAtBefore(Instant now);

}
