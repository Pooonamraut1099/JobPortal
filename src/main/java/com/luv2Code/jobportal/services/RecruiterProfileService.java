package com.luv2Code.jobportal.services;

import java.util.Optional;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.luv2Code.jobportal.entity.RecruiterProfile;
import com.luv2Code.jobportal.entity.Users;
import com.luv2Code.jobportal.repository.RecruiterProfileRepository;
import com.luv2Code.jobportal.repository.UserRepository;

@Service
public class RecruiterProfileService {

	private final RecruiterProfileRepository recruiterRepository ;
	private final UserRepository userRepository;
	
	public RecruiterProfileService(RecruiterProfileRepository recruiteRepository,UserRepository userRepository) {
		this.recruiterRepository = recruiteRepository;
		this.userRepository=userRepository;
	}
	
	public Optional<RecruiterProfile> getOne(Integer id){
		return recruiterRepository.findById(id);
	}

	public RecruiterProfile addNew(RecruiterProfile recruiterProfile) {
        return recruiterRepository.save(recruiterProfile);
    }

	public RecruiterProfile getCurrentRecruiterProfile() {
		Authentication authentication =  SecurityContextHolder.getContext().getAuthentication();
		if(!(authentication instanceof AnonymousAuthenticationToken)) {
		String currentUsername = authentication.getName();
		Users users =  userRepository.findByEmail(currentUsername).orElseThrow(()->new UsernameNotFoundException("User not found"));
		Optional<RecruiterProfile>recruiterProfile = getOne(users.getUserId());
		return recruiterProfile.orElse(null);
		}
		else return null;
	}
}
