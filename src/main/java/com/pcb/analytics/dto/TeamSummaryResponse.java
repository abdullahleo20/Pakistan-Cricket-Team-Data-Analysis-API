package com.pcb.analytics.dto;

import java.util.Map;

/**
 * Overall team-level summary statistics across all recorded matches.
 */
public class TeamSummaryResponse {

    private long totalMatches;
    private long wins;
    private long losses;
    private long draws;
    private long ties;
    private long noResults;
    private double winPercentage;
    private Map<String, Long> matchesByFormat;

    public TeamSummaryResponse() {
    }

    public TeamSummaryResponse(long totalMatches, long wins, long losses, long draws, long ties,
                                long noResults, double winPercentage, Map<String, Long> matchesByFormat) {
        this.totalMatches = totalMatches;
        this.wins = wins;
        this.losses = losses;
        this.draws = draws;
        this.ties = ties;
        this.noResults = noResults;
        this.winPercentage = winPercentage;
        this.matchesByFormat = matchesByFormat;
    }

    public long getTotalMatches() {
        return totalMatches;
    }

    public void setTotalMatches(long totalMatches) {
        this.totalMatches = totalMatches;
    }

    public long getWins() {
        return wins;
    }

    public void setWins(long wins) {
        this.wins = wins;
    }

    public long getLosses() {
        return losses;
    }

    public void setLosses(long losses) {
        this.losses = losses;
    }

    public long getDraws() {
        return draws;
    }

    public void setDraws(long draws) {
        this.draws = draws;
    }

    public long getTies() {
        return ties;
    }

    public void setTies(long ties) {
        this.ties = ties;
    }

    public long getNoResults() {
        return noResults;
    }

    public void setNoResults(long noResults) {
        this.noResults = noResults;
    }

    public double getWinPercentage() {
        return winPercentage;
    }

    public void setWinPercentage(double winPercentage) {
        this.winPercentage = winPercentage;
    }

    public Map<String, Long> getMatchesByFormat() {
        return matchesByFormat;
    }

    public void setMatchesByFormat(Map<String, Long> matchesByFormat) {
        this.matchesByFormat = matchesByFormat;
    }
}
