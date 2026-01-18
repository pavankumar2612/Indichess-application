package com.example.IndiChessBackend.model.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SignupRequest {
    @NotBlank(message = "Username is required")
    @Size(min = 4, max = 50, message = "Username must have characters between 4 and 50")
    private final String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private final String emailId;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 512, message = "Password must have characters between 6 and 512")
    private final String password;

    public SignupRequest(String username, String emailId, String password) {
        this.username = username;
        this.emailId = emailId;
        this.password = password;
    }

    public String username() { return username; }
    public String emailId() { return emailId; }
    public String password() { return password; }
    
    // Standard getters
    public String getUsername() { return username; }
    public String getEmailId() { return emailId; }
    public String getPassword() { return password; }
}


