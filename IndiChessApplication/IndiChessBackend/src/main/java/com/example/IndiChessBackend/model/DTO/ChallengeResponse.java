package com.example.IndiChessBackend.model.DTO;

import com.example.IndiChessBackend.model.GameType;

public class ChallengeResponse {
    private final String challengeId;
    private final String fromUsername;
    private final String toUsername;
    private final GameType gameType;
    private final Long timestamp;

    public ChallengeResponse(String challengeId, String fromUsername, String toUsername, GameType gameType, Long timestamp) {
        this.challengeId = challengeId;
        this.fromUsername = fromUsername;
        this.toUsername = toUsername;
        this.gameType = gameType;
        this.timestamp = timestamp;
    }

    public String challengeId() { return challengeId; }
    public String fromUsername() { return fromUsername; }
    public String toUsername() { return toUsername; }
    public GameType gameType() { return gameType; }
    public Long timestamp() { return timestamp; }

    public String getChallengeId() { return challengeId; }
    public String getFromUsername() { return fromUsername; }
    public String getToUsername() { return toUsername; }
    public GameType getGameType() { return gameType; }
    public Long getTimestamp() { return timestamp; }
}

