package com.payvault.service;

import java.util.UUID;

import com.payvault.dto.UserRequestDto;
import com.payvault.entity.User;

public interface UserService {

	User creatUser(UserRequestDto dto);

	User updateUser(UUID id, UserRequestDto dto);

	User getById(UUID id);

	public void deleteById(UUID id);

}
