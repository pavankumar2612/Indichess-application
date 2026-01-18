package com.example.IndiChessBackend.model.DTO;

import com.example.IndiChessBackend.model.GameType;

public class ChallengeRequest {
    private final String opponentUsername;
    private final GameType gameType;

    public ChallengeRequest(String opponentUsername, GameType gameType) {
        this.opponentUsername = opponentUsername;
        this.gameType = gameType;
    }

    public String opponentUsername() { return opponentUsername; }
    public GameType gameType() { return gameType; }
    
    // Standard getters as well for compatibility if needed (records use field name)
    public String getOpponentUsername() { return opponentUsername; }
    public GameType getGameType() { return gameType; }
}

