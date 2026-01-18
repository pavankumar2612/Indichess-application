package com.example.IndiChessBackend.model.DTO;

public class UserSearchResponse {
    private final Long userId;
    private final String username;

    public UserSearchResponse(Long userId, String username) {
        this.userId = userId;
        this.username = username;
    }

    public Long userId() { return userId; }
    public String username() { return username; }

    public Long getUserId() { return userId; }
    public String getUsername() { return username; }
}

