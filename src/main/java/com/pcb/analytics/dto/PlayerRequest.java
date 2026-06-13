package com.pcb.analytics.dto;

import com.pcb.analytics.model.PlayerRole;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

/**
 * Request payload used to create or update a {@link com.pcb.analytics.model.Player}.
 */
public class PlayerRequest {

    @NotBlank(message = "Player name is required")
    @Size(max = 100, message = "Player name must not exceed 100 characters")
    private String name;

    @NotNull(message = "Player role is required")
    private PlayerRole role;

    @NotBlank(message = "Batting style is required")
    private String battingStyle;

    private String bowlingStyle;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @NotNull(message = "Jersey number is required")
    @Min(value = 0, message = "Jersey number must be between 0 and 99")
    @Max(value = 99, message = "Jersey number must be between 0 and 99")
    private Integer jerseyNumber;

    private boolean active = true;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PlayerRole getRole() {
        return role;
    }

    public void setRole(PlayerRole role) {
        this.role = role;
    }

    public String getBattingStyle() {
        return battingStyle;
    }

    public void setBattingStyle(String battingStyle) {
        this.battingStyle = battingStyle;
    }

    public String getBowlingStyle() {
        return bowlingStyle;
    }

    public void setBowlingStyle(String bowlingStyle) {
        this.bowlingStyle = bowlingStyle;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Integer getJerseyNumber() {
        return jerseyNumber;
    }

    public void setJerseyNumber(Integer jerseyNumber) {
        this.jerseyNumber = jerseyNumber;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
