package com.luv2Code.jobportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luv2Code.jobportal.entity.JobPostActivity;
import com.luv2Code.jobportal.entity.JobSeekerApply;
import com.luv2Code.jobportal.entity.JobSeekerProfile;

public interface JobSeekerApplyRepository extends JpaRepository<JobSeekerApply,Integer>{

	List<JobSeekerApply>findByUserId(JobSeekerProfile userId);
	
	List<JobSeekerApply> findByJob(JobPostActivity job);
}
