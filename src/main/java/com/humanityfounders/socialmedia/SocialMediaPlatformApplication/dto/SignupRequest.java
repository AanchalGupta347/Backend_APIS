package com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.model.User;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SignupRequest {
    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @NotNull(message = "User type is required")
    private User.UserType userType;

    @NotBlank(message = "Profile headline is required")
    private String profileHeadline;

    @NotBlank(message = "Address is required")
    private String address;
}
