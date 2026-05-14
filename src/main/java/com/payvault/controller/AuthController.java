package com.payvault.controller;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payvault.dto.AuthResponseDto;
import com.payvault.dto.LoginRequestDto;
import com.payvault.dto.RefreshRequestDto;
import com.payvault.response.ResponseHandler;
import com.payvault.service.AuthServiceImple;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthServiceImple authService;

	public AuthController(AuthServiceImple authService) {
		this.authService = authService;
	}
	// ================= LOGIN =================

	@PostMapping("/login")
	public ResponseHandler login(@Valid @RequestBody LoginRequestDto dto, HttpServletRequest request) {

		ResponseHandler response = new ResponseHandler();

		try {

			AuthResponseDto authResponse = authService.login(dto, request);

			response.setStatus(true);
			response.setData(authResponse);
			response.setMessage("Login successful");
			response.setTotalRecords(1);

		} catch (BadCredentialsException e) {

			response.setStatus(false);
			response.setData(null);
			response.setMessage("Invalid email or password");

		} catch (Exception e) {

			e.printStackTrace();

			response.setStatus(false);
			response.setData(null);
			response.setMessage("Something went wrong");
		}

		return response;
	}

	// ================= REFRESH TOKEN =================

	@PostMapping("/refresh")
	public ResponseHandler refresh(@Valid @RequestBody RefreshRequestDto dto) {

		ResponseHandler response = new ResponseHandler();

		try {

			AuthResponseDto authResponse = authService.refresh(dto.getRefreshToken());

			response.setStatus(true);
			response.setData(authResponse);
			response.setMessage("Token refreshed successfully");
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

	// ================= LOGOUT =================

	@PostMapping("/logout")
	public ResponseHandler logout(@RequestBody RefreshRequestDto dto) {

		ResponseHandler response = new ResponseHandler();

		try {

			authService.logout(dto.getRefreshToken());

			response.setStatus(true);
			response.setData(null);
			response.setMessage("Logout successful");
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
}
