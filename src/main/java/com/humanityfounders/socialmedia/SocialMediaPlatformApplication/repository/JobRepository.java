package com.humanityfounders.socialmedia.SocialMediaPlatformApplication.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.model.Job;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {}
