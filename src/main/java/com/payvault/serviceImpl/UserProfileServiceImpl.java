package com.payvault.serviceImpl;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.payvault.dto.UserProfileDto;
import com.payvault.entity.User;
import com.payvault.entity.UserProfile;
import com.payvault.enums.KycStatus;
import com.payvault.repository.UserProfileRepository;
import com.payvault.repository.UserRepository;
import com.payvault.service.UserProfileService;

@Service
public class UserProfileServiceImpl implements UserProfileService {

	private final UserRepository userRepo;
	private final UserProfileRepository userProfileRepo;

	public UserProfileServiceImpl(UserRepository userRepo, UserProfileRepository userProfileRepo) {
		this.userRepo = userRepo;
		this.userProfileRepo = userProfileRepo;
	}

	@Override
	public UserProfile createUserProfile(UserProfileDto dto) {

		User user = userRepo.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found"));
		UserProfile profile = new UserProfile();

		profile.setUser(user);
		profile.setAddressLine1(dto.getAddressLine1());
		profile.setAddressLine2(dto.getAddressLine2());
		profile.setCity(dto.getCity());
		profile.setCountry(dto.getCountry());
		profile.setDateOfBirth(dto.getDateOfBirth());
		profile.setPostalCode(dto.getPostalCode());
		profile.setState(dto.getState());
		profile.setKycStatus(KycStatus.PENDING);
		profile.setStatus('Y');
		return userProfileRepo.save(profile);
	}

	@Override
	public UserProfile updateUserProfile(UUID id, UserProfileDto dto) {

		UserProfile existing = userProfileRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("User Profile not found"));

		existing.setAddressLine1(dto.getAddressLine1());
		existing.setAddressLine2(dto.getAddressLine2());
		existing.setCity(dto.getCity());
		existing.setCountry(dto.getCountry());
		existing.setDateOfBirth(dto.getDateOfBirth());
		existing.setPostalCode(dto.getPostalCode());
		if (dto.getKycStatus() != null) {
			existing.setKycStatus(dto.getKycStatus());
		}

		return userProfileRepo.save(existing);
	}

	@Override
	public User getById(UUID id) {

		return userProfileRepo.findByIdAndStatus(id, 'Y')
				.orElseThrow(() -> new RuntimeException("User Profile not found"));
	}

	@Override
	public void deleteById(UUID id) {
		Optional<UserProfile> byId = userProfileRepo.findById(id);
		if (byId.isPresent()) {
			UserProfile checkStatus = byId.get();
			if (checkStatus.getStatus() == 'Y') {
				checkStatus.setStatus('N');
				userProfileRepo.save(checkStatus);
			}
		} else {
			throw new IllegalArgumentException("Can't Delete record because id is not present");
		}
	}

}
