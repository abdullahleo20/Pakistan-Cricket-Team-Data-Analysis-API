package com.pcb.analytics.dto;

import jakarta.validation.constraints.*;

/**
 * Request payload used to create or update a {@link com.pcb.analytics.model.Performance}
 * record linking a player to a match.
 */
public class PerformanceRequest {

    @NotNull(message = "Player id is required")
    private Long playerId;

    @NotNull(message = "Match id is required")
    private Long matchId;

    @Min(value = 0, message = "Runs scored must be non-negative")
    private Integer runsScored = 0;

    @Min(value = 0, message = "Balls faced must be non-negative")
    private Integer ballsFaced = 0;

    @Min(value = 0, message = "Fours must be non-negative")
    private Integer fours = 0;

    @Min(value = 0, message = "Sixes must be non-negative")
    private Integer sixes = 0;

    private boolean wasOut = false;

    @DecimalMin(value = "0.0", message = "Overs bowled must be non-negative")
    private Double oversBowled = 0.0;

    @Min(value = 0, message = "Runs conceded must be non-negative")
    private Integer runsConceded = 0;

    @Min(value = 0, message = "Wickets taken must be non-negative")
    @Max(value = 10, message = "Wickets taken cannot exceed 10")
    private Integer wicketsTaken = 0;

    @Min(value = 0, message = "Catches must be non-negative")
    private Integer catches = 0;

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }

    public Long getMatchId() {
        return matchId;
    }

    public void setMatchId(Long matchId) {
        this.matchId = matchId;
    }

    public Integer getRunsScored() {
        return runsScored;
    }

    public void setRunsScored(Integer runsScored) {
        this.runsScored = runsScored;
    }

    public Integer getBallsFaced() {
        return ballsFaced;
    }

    public void setBallsFaced(Integer ballsFaced) {
        this.ballsFaced = ballsFaced;
    }

    public Integer getFours() {
        return fours;
    }

    public void setFours(Integer fours) {
        this.fours = fours;
    }

    public Integer getSixes() {
        return sixes;
    }

    public void setSixes(Integer sixes) {
        this.sixes = sixes;
    }

    public boolean isWasOut() {
        return wasOut;
    }

    public void setWasOut(boolean wasOut) {
        this.wasOut = wasOut;
    }

    public Double getOversBowled() {
        return oversBowled;
    }

    public void setOversBowled(Double oversBowled) {
        this.oversBowled = oversBowled;
    }

    public Integer getRunsConceded() {
        return runsConceded;
    }

    public void setRunsConceded(Integer runsConceded) {
        this.runsConceded = runsConceded;
    }

    public Integer getWicketsTaken() {
        return wicketsTaken;
    }

    public void setWicketsTaken(Integer wicketsTaken) {
        this.wicketsTaken = wicketsTaken;
    }

    public Integer getCatches() {
        return catches;
    }

    public void setCatches(Integer catches) {
        this.catches = catches;
    }
}
