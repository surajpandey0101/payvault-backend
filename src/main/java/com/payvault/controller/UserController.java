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

import com.payvault.dto.UserRequestDto;
import com.payvault.entity.User;
import com.payvault.response.ResponseHandler;
import com.payvault.service.UserService;

//@CrossOrigin(origins = "http://localhost:5174")
@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;

	// Constructor Injection
	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping
	public ResponseHandler createUser(@RequestBody UserRequestDto dto) {

		ResponseHandler response = new ResponseHandler();

		try {

			User createdUser = userService.creatUser(dto);

			response.setStatus(true);
			response.setData(createdUser);
			response.setMessage("User created successfully");
			response.setTotalRecords(1);

		} catch (IllegalArgumentException e) {

			response.setStatus(false);
			response.setData(null);
			response.setMessage(e.getMessage());

		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(false);
			response.setData(null);
			response.setMessage("Something went wrong");
		}

		return response;
	}

	@GetMapping("/{id}")
	public ResponseHandler getUserById(@PathVariable UUID id) {

		ResponseHandler response = new ResponseHandler();

		try {

			User user = userService.getById(id);

			response.setStatus(true);
			response.setData(user);
			response.setMessage("User fetched successfully");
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

	@PutMapping("/{id}")
	public ResponseHandler updateUser(@PathVariable UUID id, @RequestBody UserRequestDto dto) {

		ResponseHandler response = new ResponseHandler();

		try {

			User updatedUser = userService.updateUser(id, dto);

			response.setStatus(true);
			response.setData(updatedUser);
			response.setMessage("User updated successfully");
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

	@DeleteMapping("/{id}")
	public ResponseHandler deleteUser(@PathVariable UUID id) {

		ResponseHandler response = new ResponseHandler();

		try {

			userService.deleteById(id);

			response.setStatus(true);
			response.setData(null);
			response.setMessage("User deleted successfully");
			response.setTotalRecords(0);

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
