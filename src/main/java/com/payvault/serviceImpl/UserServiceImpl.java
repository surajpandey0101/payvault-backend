package com.payvault.serviceImpl;

import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.payvault.dto.UserRequestDto;
import com.payvault.entity.User;
import com.payvault.exception.DuplicateResourceException;
import com.payvault.exception.ResourceNotFoundException;
import com.payvault.repository.UserRepository;
import com.payvault.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepo;
	private final PasswordEncoder passwordEncoder;

	public UserServiceImpl(UserRepository userRepo, PasswordEncoder passwordEncoder) {
		this.userRepo = userRepo;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public User creatUser(UserRequestDto dto) {

		User user = new User();
		if (userRepo.existsByEmailId(dto.getEmailId())) {
			throw new DuplicateResourceException("Email already registered: " + dto.getEmailId());
		}
		user.setFirstName(dto.getFirstName());
		user.setEmailId(dto.getEmailId());
		user.setLastName(dto.getLastName());
		user.setPasswordHash(passwordEncoder.encode(dto.getPasswordHash()));
		user.setMobNumber(dto.getMobNumber());
//		user.setRole("USER"); // default role
//		user.setRole("USER");
		user.setIsVerified(false); // not verified yet
		user.setIsActive(true); // active by default

		return userRepo.save(user);
	}

	@Override
	public User updateUser(UUID id, UserRequestDto dto) {

		User existing = getById(id);
		if (!existing.getEmailId().equals(dto.getEmailId()) && userRepo.existsByEmailId(dto.getEmailId())) {
			throw new DuplicateResourceException("Email already in use : " + dto.getEmailId());
		}

		existing.setFirstName(dto.getFirstName());
		existing.setLastName(dto.getLastName());
		existing.setEmailId(dto.getEmailId());
		// Re‑encode password even on update (you may decide to skip if null)
		existing.setPasswordHash(passwordEncoder.encode(dto.getPasswordHash()));
		existing.setMobNumber(dto.getMobNumber());
		// role, isVerified, isActive are not updated from DTO – keep existing values

		return userRepo.save(existing);
	}

	@Override
	@Transactional(readOnly = true)
	public User getById(UUID id) {
		return userRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
	}

	@Override
	public void deleteById(UUID id) {
		User user = getById(id);
		user.setIsActive(false); // soft delete
		userRepo.save(user);
	}

}
