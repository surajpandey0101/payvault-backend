package com.payvault.Security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.payvault.entity.User;
import com.payvault.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	private final UserRepository userRepo;

	public CustomUserDetailsService(UserRepository userRepo) {
		this.userRepo = userRepo;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

		User user = userRepo.findByEmailId(email)

				.orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

		return new org.springframework.security.core.userdetails.User(

				user.getEmailId(),

				user.getPasswordHash(),

				user.getIsActive(), // enabled

				true, // accountNonExpired

				true, // credentialsNonExpired

				true, // accountNonLocked

				List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())));
	}
}
