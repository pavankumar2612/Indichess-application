package com.example.IndiChessBackend.model.DTO;

import com.example.IndiChessBackend.model.GameType;
import jakarta.validation.constraints.NotNull;

public class StartMatchRequest {
    @NotNull(message = "gameType is required")
    private final GameType gameType;

    // No-arg constructor might be needed for JSON deserialization if no creators
    // But @JsonCreator with constructor usually works.
    // For safety with frameworks, adding a default constructor but GameType is final?
    // Jackson can handle constructor injection.
    
    public StartMatchRequest() {
        this.gameType = null; // Or logic to handle default
    }

    public StartMatchRequest(GameType gameType) {
        this.gameType = gameType;
    }

    public GameType gameType() { return gameType; }
    public GameType getGameType() { return gameType; }
}


