package com.humanityfounders.socialmedia.SocialMediaPlatformApplication.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.model.User;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    List<User> findByUserType(User.UserType userType);
}
