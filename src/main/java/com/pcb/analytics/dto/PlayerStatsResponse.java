package com.pcb.analytics.dto;

/**
 * Aggregated career statistics for a single player, computed from
 * all of their {@link com.pcb.analytics.model.Performance} records.
 */
public class PlayerStatsResponse {

    private Long playerId;
    private String playerName;
    private long innings;
    private long totalRuns;
    private long totalWickets;
    private long timesOut;
    private double battingAverage;

    public PlayerStatsResponse() {
    }

    public PlayerStatsResponse(Long playerId, String playerName, long innings, long totalRuns,
                                long totalWickets, long timesOut, double battingAverage) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.innings = innings;
        this.totalRuns = totalRuns;
        this.totalWickets = totalWickets;
        this.timesOut = timesOut;
        this.battingAverage = battingAverage;
    }

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public long getInnings() {
        return innings;
    }

    public void setInnings(long innings) {
        this.innings = innings;
    }

    public long getTotalRuns() {
        return totalRuns;
    }

    public void setTotalRuns(long totalRuns) {
        this.totalRuns = totalRuns;
    }

    public long getTotalWickets() {
        return totalWickets;
    }

    public void setTotalWickets(long totalWickets) {
        this.totalWickets = totalWickets;
    }

    public long getTimesOut() {
        return timesOut;
    }

    public void setTimesOut(long timesOut) {
        this.timesOut = timesOut;
    }

    public double getBattingAverage() {
        return battingAverage;
    }

    public void setBattingAverage(double battingAverage) {
        this.battingAverage = battingAverage;
    }
}
