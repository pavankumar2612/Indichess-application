package com.example.IndiChessBackend.model.DTO;

import com.example.IndiChessBackend.model.GameType;

public class MatchmakingStatusResponse {
    private final String status;
    private final Long matchId;
    private final GameType gameType;

    public MatchmakingStatusResponse(String status, Long matchId, GameType gameType) {
        this.status = status;
        this.matchId = matchId;
        this.gameType = gameType;
    }

    // Record style accessors
    public String status() { return status; }
    public Long matchId() { return matchId; }
    public GameType gameType() { return gameType; }

    // Bean style getters
    public String getStatus() { return status; }
    public Long getMatchId() { return matchId; }
    public GameType getGameType() { return gameType; }
}


