package com.example.IndiChessBackend.model;

import jakarta.persistence.*;


import java.time.LocalDateTime;

@Entity
@Table(
        name = "moves",
        uniqueConstraints = @UniqueConstraint(columnNames = {"match_id", "ply"})
)
public class Move {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "match_id", nullable = false)
    private Match match;

    private int ply;            // 1..N (half-move index)
    private int moveNumber;     // 1,2,3...

    @Enumerated(EnumType.STRING)
    private PieceColor color;   // WHITE / BLACK

    private String uci;         // e2e4
    private String san;         // e4

    private String fenBefore;
    private String fenAfter;

    // private Integer moveTimeMs;

    private LocalDateTime createdAt;

    public Move() {
    }

    public Move(Match match, int ply, int moveNumber, PieceColor color, String uci, String san, String fenBefore, String fenAfter, LocalDateTime createdAt) {
        this.match = match;
        this.ply = ply;
        this.moveNumber = moveNumber;
        this.color = color;
        this.uci = uci;
        this.san = san;
        this.fenBefore = fenBefore;
        this.fenAfter = fenAfter;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Match getMatch() {
        return match;
    }

    public void setMatch(Match match) {
        this.match = match;
    }

    public int getPly() {
        return ply;
    }

    public void setPly(int ply) {
        this.ply = ply;
    }

    public int getMoveNumber() {
        return moveNumber;
    }

    public void setMoveNumber(int moveNumber) {
        this.moveNumber = moveNumber;
    }

    public PieceColor getColor() {
        return color;
    }

    public void setColor(PieceColor color) {
        this.color = color;
    }

    public String getUci() {
        return uci;
    }

    public void setUci(String uci) {
        this.uci = uci;
    }

    public String getSan() {
        return san;
    }

    public void setSan(String san) {
        this.san = san;
    }

    public String getFenBefore() {
        return fenBefore;
    }

    public void setFenBefore(String fenBefore) {
        this.fenBefore = fenBefore;
    }

    public String getFenAfter() {
        return fenAfter;
    }

    public void setFenAfter(String fenAfter) {
        this.fenAfter = fenAfter;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

