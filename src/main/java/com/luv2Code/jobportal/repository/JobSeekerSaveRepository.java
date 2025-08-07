package com.luv2Code.jobportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luv2Code.jobportal.entity.JobPostActivity;
import com.luv2Code.jobportal.entity.JobSeekerProfile;
import com.luv2Code.jobportal.entity.JobSeekerSave;

public interface JobSeekerSaveRepository extends JpaRepository<JobSeekerSave,Integer>{

	List<JobSeekerSave>findByUserId(JobSeekerProfile userAccountId);
	
	List<JobSeekerSave>findByJob(JobPostActivity job);
}
