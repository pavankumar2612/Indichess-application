package com.example.IndiChessBackend.model.DTO;

public class UserResponseDto {
    private final Long userId;
    private final String username;
    private final String emailId;
    private final Integer rating;
    private final String pfpUrl;
    private final String country;

    public UserResponseDto(Long userId, String username, String emailId, Integer rating, String pfpUrl, String country) {
        this.userId = userId;
        this.username = username;
        this.emailId = emailId;
        this.rating = rating;
        this.pfpUrl = pfpUrl;
        this.country = country;
    }

    public Long userId() { return userId; }
    public String username() { return username; }
    public String emailId() { return emailId; }
    public Integer rating() { return rating; }
    public String pfpUrl() { return pfpUrl; }
    public String country() { return country; }

    public Long getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getEmailId() { return emailId; }
    public Integer getRating() { return rating; }
    public String getPfpUrl() { return pfpUrl; }
    public String getCountry() { return country; }
}


