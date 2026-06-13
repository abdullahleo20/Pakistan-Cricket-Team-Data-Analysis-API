package com.pcb.analytics.dto;

import com.pcb.analytics.model.MatchFormat;
import com.pcb.analytics.model.MatchResult;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/**
 * Request payload used to create or update a {@link com.pcb.analytics.model.Match}.
 */
public class MatchRequest {

    @NotBlank(message = "Opponent name is required")
    private String opponent;

    @NotBlank(message = "Venue is required")
    private String venue;

    @NotNull(message = "Match date is required")
    private LocalDate matchDate;

    @NotNull(message = "Match format is required")
    private MatchFormat format;

    @NotNull(message = "Match result is required")
    private MatchResult result;

    @Min(value = 0, message = "Pakistan's score must be non-negative")
    private Integer pakistanScore;

    @Min(value = 0, message = "Opponent's score must be non-negative")
    private Integer opponentScore;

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
}
