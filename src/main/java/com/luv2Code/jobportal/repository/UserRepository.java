package com.luv2Code.jobportal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luv2Code.jobportal.entity.Users;

public interface UserRepository extends JpaRepository<Users,Integer>{

	Optional <Users>findByEmail(String email);
}
