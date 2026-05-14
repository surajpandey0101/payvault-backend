package com.payvault.controller;

import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payvault.dto.UserProfileDto;
import com.payvault.entity.User;
import com.payvault.entity.UserProfile;
import com.payvault.response.ResponseHandler;
import com.payvault.service.UserProfileService;

@RestController
@RequestMapping("/api/user-profile")
public class UserProfileController {

	private final UserProfileService userProfileService;

	public UserProfileController(UserProfileService userProfileService) {
		this.userProfileService = userProfileService;
	}

	// ================= CREATE =================

	@PostMapping
	public ResponseHandler createUserProfile(@RequestBody UserProfileDto dto) {

		ResponseHandler response = new ResponseHandler();

		try {

			UserProfile createdProfile = userProfileService.createUserProfile(dto);

			response.setStatus(true);
			response.setData(createdProfile);
			response.setMessage("User Profile created successfully");
			response.setTotalRecords(1);

		} catch (IllegalArgumentException e) {

			response.setStatus(false);
			response.setData(null);
			response.setMessage(e.getMessage());

		} catch (Exception e) {

			response.setStatus(false);
			response.setData(null);
			response.setMessage("Something went wrong");
		}

		return response;
	}

	// ================= UPDATE =================

	@PutMapping("/{id}")
	public ResponseHandler updateUserProfile(@PathVariable UUID id, @RequestBody UserProfileDto dto) {

		ResponseHandler response = new ResponseHandler();

		try {

			UserProfile updatedProfile = userProfileService.updateUserProfile(id, dto);

			response.setStatus(true);
			response.setData(updatedProfile);
			response.setMessage("User Profile updated successfully");
			response.setTotalRecords(1);

		} catch (IllegalArgumentException e) {

			response.setStatus(false);
			response.setData(null);
			response.setMessage(e.getMessage());

		} catch (Exception e) {

			response.setStatus(false);
			response.setData(null);
			response.setMessage("Something went wrong");
		}

		return response;
	}

	// ================= GET BY ID =================

	@GetMapping("/{id}")
	public ResponseHandler getUserProfileById(@PathVariable UUID id) {

		ResponseHandler response = new ResponseHandler();

		try {

			User profile = userProfileService.getById(id);

			response.setStatus(true);
			response.setData(profile);
			response.setMessage("User Profile fetched successfully");
			response.setTotalRecords(1);

		} catch (IllegalArgumentException e) {

			response.setStatus(false);
			response.setData(null);
			response.setMessage(e.getMessage());

		} catch (Exception e) {

			response.setStatus(false);
			response.setData(null);
			response.setMessage("Something went wrong");
		}

		return response;
	}

	// ================= DELETE =================

	@DeleteMapping("/{id}")
	public ResponseHandler deleteUserProfile(@PathVariable UUID id) {

		ResponseHandler response = new ResponseHandler();

		try {

			userProfileService.deleteById(id);

			response.setStatus(true);
			response.setData(null);
			response.setMessage("User Profile deleted successfully");
			response.setTotalRecords(1);

		} catch (IllegalArgumentException e) {

			response.setStatus(false);
			response.setData(null);
			response.setMessage(e.getMessage());

		} catch (Exception e) {

			response.setStatus(false);
			response.setData(null);
			response.setMessage("Something went wrong");
		}

		return response;
	}
}
