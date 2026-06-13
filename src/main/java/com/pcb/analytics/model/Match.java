package com.pcb.analytics.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents an international match played by the Pakistan cricket team.
 */
@Entity
@Table(name = "matches")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Opponent name is required")
    @Column(nullable = false, length = 100)
    private String opponent;

    @NotBlank(message = "Venue is required")
    @Column(nullable = false, length = 150)
    private String venue;

    @NotNull(message = "Match date is required")
    @Column(name = "match_date", nullable = false)
    private LocalDate matchDate;

    @NotNull(message = "Match format is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MatchFormat format;

    @NotNull(message = "Match result is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MatchResult result;

    @Min(value = 0, message = "Pakistan's score must be non-negative")
    @Column(name = "pakistan_score")
    private Integer pakistanScore;

    @Min(value = 0, message = "Opponent's score must be non-negative")
    @Column(name = "opponent_score")
    private Integer opponentScore;

    @JsonIgnore
    @OneToMany(mappedBy = "match", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Performance> performances = new ArrayList<>();

    public Match() {
    }

    public Match(String opponent, String venue, LocalDate matchDate, MatchFormat format,
                  MatchResult result, Integer pakistanScore, Integer opponentScore) {
        this.opponent = opponent;
        this.venue = venue;
        this.matchDate = matchDate;
        this.format = format;
        this.result = result;
        this.pakistanScore = pakistanScore;
        this.opponentScore = opponentScore;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOpponent() {
        return opponent;
    }

    public void setOpponent(String opponent) {
        this.opponent = opponent;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public LocalDate getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(LocalDate matchDate) {
        this.matchDate = matchDate;
    }

    public MatchFormat getFormat() {
        return format;
    }

    public void setFormat(MatchFormat format) {
        this.format = format;
    }

    public MatchResult getResult() {
        return result;
    }

    public void setResult(MatchResult result) {
        this.result = result;
    }

    public Integer getPakistanScore() {
        return pakistanScore;
    }

    public void setPakistanScore(Integer pakistanScore) {
        this.pakistanScore = pakistanScore;
    }

    public Integer getOpponentScore() {
        return opponentScore;
    }

    public void setOpponentScore(Integer opponentScore) {
        this.opponentScore = opponentScore;
    }

    public List<Performance> getPerformances() {
        return performances;
    }

    public void setPerformances(List<Performance> performances) {
        this.performances = performances;
    }
}
