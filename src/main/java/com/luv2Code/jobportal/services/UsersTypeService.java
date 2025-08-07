package com.luv2Code.jobportal.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.luv2Code.jobportal.entity.UsersType;
import com.luv2Code.jobportal.repository.UsersTypeRepository;

@Service
public class UsersTypeService {
	
	private UsersTypeRepository usersTypeRepository;

	public UsersTypeService(UsersTypeRepository usersTypeRepository) {
		this.usersTypeRepository = usersTypeRepository;
	}
	
	public List<UsersType>getAll(){
		return usersTypeRepository.findAll();
	}
}
