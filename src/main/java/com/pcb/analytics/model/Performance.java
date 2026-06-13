package com.pcb.analytics.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * Represents a single player's batting, bowling and fielding performance
 * in a specific match. This is the link entity between {@link Player}
 * and {@link Match}.
 */
@Entity
@Table(name = "performances", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"player_id", "match_id"})
})
public class Performance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Player is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    @JsonIgnoreProperties({"performances"})
    private Player player;

    @NotNull(message = "Match is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "match_id", nullable = false)
    @JsonIgnoreProperties({"performances"})
    private Match match;

    @Min(value = 0, message = "Runs scored must be non-negative")
    @Column(name = "runs_scored")
    private Integer runsScored = 0;

    @Min(value = 0, message = "Balls faced must be non-negative")
    @Column(name = "balls_faced")
    private Integer ballsFaced = 0;

    @Min(value = 0, message = "Fours must be non-negative")
    private Integer fours = 0;

    @Min(value = 0, message = "Sixes must be non-negative")
    private Integer sixes = 0;

    @Column(name = "was_out")
    private boolean wasOut = false;

    @DecimalMin(value = "0.0", message = "Overs bowled must be non-negative")
    @Column(name = "overs_bowled")
    private Double oversBowled = 0.0;

    @Min(value = 0, message = "Runs conceded must be non-negative")
    @Column(name = "runs_conceded")
    private Integer runsConceded = 0;

    @Min(value = 0, message = "Wickets taken must be non-negative")
    @Max(value = 10, message = "Wickets taken cannot exceed 10")
    @Column(name = "wickets_taken")
    private Integer wicketsTaken = 0;

    @Min(value = 0, message = "Catches must be non-negative")
    private Integer catches = 0;

    public Performance() {
    }

    public Performance(Player player, Match match, Integer runsScored, Integer ballsFaced,
                        Integer fours, Integer sixes, boolean wasOut, Double oversBowled,
                        Integer runsConceded, Integer wicketsTaken, Integer catches) {
        this.player = player;
        this.match = match;
        this.runsScored = runsScored;
        this.ballsFaced = ballsFaced;
        this.fours = fours;
        this.sixes = sixes;
        this.wasOut = wasOut;
        this.oversBowled = oversBowled;
        this.runsConceded = runsConceded;
        this.wicketsTaken = wicketsTaken;
        this.catches = catches;
    }

    /**
     * Computes the batting strike rate (runs per 100 balls).
     * Returns 0.0 if no balls were faced, to avoid division by zero.
     */
    @Transient
    public double getStrikeRate() {
        if (ballsFaced == null || ballsFaced == 0) {
            return 0.0;
        }
        return Math.round((runsScored * 100.0 / ballsFaced) * 100.0) / 100.0;
    }

    /**
     * Computes the bowling economy rate (runs conceded per over).
     * Returns 0.0 if no overs were bowled, to avoid division by zero.
     */
    @Transient
    public double getEconomyRate() {
        if (oversBowled == null || oversBowled == 0.0) {
            return 0.0;
        }
        return Math.round((runsConceded / oversBowled) * 100.0) / 100.0;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Match getMatch() {
        return match;
    }

    public void setMatch(Match match) {
        this.match = match;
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
