package com.payvault.service;

import java.util.UUID;

import com.payvault.dto.UserProfileDto;
import com.payvault.entity.User;
import com.payvault.entity.UserProfile;

public interface UserProfileService {

	UserProfile createUserProfile(UserProfileDto dto);

	UserProfile updateUserProfile(UUID id, UserProfileDto dto);

	User getById(UUID id);

	public void deleteById(UUID id);

}
