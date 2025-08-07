package com.luv2Code.jobportal.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.luv2Code.jobportal.entity.Users;
import com.luv2Code.jobportal.repository.UserRepository;
import com.luv2Code.jobportal.util.CustomUserDetails;

@Service
public class CustomUserDetailsService implements UserDetailsService{

	private final UserRepository userRepository;
	
	public CustomUserDetailsService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	    Users user = userRepository.findByEmail(username)
	        .orElseThrow(() -> new UsernameNotFoundException("Could not find user"));
	    return new CustomUserDetails(user);
	}


}
