package com.payvault.service;

import java.time.Instant;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.payvault.dto.AuthResponseDto;
import com.payvault.dto.ForgotPasswordDto;
import com.payvault.dto.ForgotResponseDto;
import com.payvault.dto.LoginRequestDto;
import com.payvault.entity.RefreshToken;
import com.payvault.entity.User;
import com.payvault.exception.InvalidTokenException;
import com.payvault.jwtAuth.JwtUtils;
import com.payvault.repository.RefreshTokenRepository;
import com.payvault.repository.UserRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class AuthServiceImple {

	private final UserRepository userRepo;
	private final RefreshTokenRepository rtRepo;
	private final JwtUtils jwtUtil;
	private final PasswordEncoder passwordEncoder;

	@Value("${jwt.refresh-expiry}")
	private long refreshExpiry;

	public AuthServiceImple(UserRepository userRepo, RefreshTokenRepository rtRepo, JwtUtils jwtUtil,
			PasswordEncoder passwordEncoder) {

		this.userRepo = userRepo;
		this.rtRepo = rtRepo;
		this.jwtUtil = jwtUtil;
		this.passwordEncoder = passwordEncoder;
	}

	// ================= LOGIN =================

	public AuthResponseDto login(LoginRequestDto dto, HttpServletRequest request) {

		User user = userRepo.findByEmailId(dto.getEmailId())
				.orElseThrow(() -> new BadCredentialsException("Invalid credentials"));

		if (!passwordEncoder.matches(dto.getPassword(), user.getPasswordHash())) {

			throw new BadCredentialsException("Invalid credentials");
		}

		String accessToken = jwtUtil.generateAccessToken(user);

		String refreshToken = jwtUtil.generateRefreshToken();

		RefreshToken rt = new RefreshToken();

		rt.setUser(user);
		rt.setToken(refreshToken);

		rt.setDeviceInfo(request.getHeader("User-Agent"));

		rt.setIpAddress(request.getRemoteAddr());

		rt.setExpiresAt(Instant.now().plusMillis(refreshExpiry));

		rtRepo.save(rt);

		return new AuthResponseDto(accessToken, refreshToken, user.getRole().name());
	}

	public ForgotResponseDto forgotPassword(ForgotPasswordDto dto) {

		Optional<User> user = userRepo.findByEmailId(dto.getEmailId());

		if (user == null) {
			return new ForgotResponseDto(false, "Email Id is not found");
		}

		if (byEmailId.isPresent()) {

		}

		return null;
	}

	// ================= REFRESH =================

	public AuthResponseDto refresh(String oldRefreshToken) {

		RefreshToken rt = rtRepo.findByToken(oldRefreshToken)
				.orElseThrow(() -> new InvalidTokenException("Refresh token not found"));

		if (rt.isRevoked()) {

			rtRepo.deleteAllByUser(rt.getUser());

			throw new InvalidTokenException("Token reuse detected. All sessions revoked");
		}

		if (rt.getExpiresAt().isBefore(Instant.now())) {

			throw new InvalidTokenException("Refresh token expired");
		}

		// Revoke old token
		rt.setRevoked(true);

		rtRepo.save(rt);

		String newAccess = jwtUtil.generateAccessToken(rt.getUser());

		String newRefresh = jwtUtil.generateRefreshToken();

		RefreshToken newRt = new RefreshToken();

		newRt.setUser(rt.getUser());
		newRt.setToken(newRefresh);

		newRt.setExpiresAt(Instant.now().plusMillis(refreshExpiry));

		rtRepo.save(newRt);

		return new AuthResponseDto(newAccess, newRefresh, rt.getUser().getRole().name());
	}

	// ================= LOGOUT =================

	public void logout(String refreshToken) {

		rtRepo.findByToken(refreshToken).ifPresent(rt -> {

			rt.setRevoked(true);

			rtRepo.save(rt);
		});
	}

	// ================= LOGOUT ALL DEVICES =================

	public void logoutAll(User user) {

		rtRepo.deleteAllByUser(user);
	}

}
