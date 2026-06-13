package com.pcb.analytics.service;

import com.pcb.analytics.dto.PerformanceRequest;
import com.pcb.analytics.dto.PlayerStatsResponse;
import com.pcb.analytics.exception.DuplicateResourceException;
import com.pcb.analytics.exception.ResourceNotFoundException;
import com.pcb.analytics.model.Match;
import com.pcb.analytics.model.Performance;
import com.pcb.analytics.model.Player;
import com.pcb.analytics.repository.MatchRepository;
import com.pcb.analytics.repository.PerformanceRepository;
import com.pcb.analytics.repository.PlayerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

/**
 * Business logic for managing {@link Performance} records, which link a
 * {@link Player} to a {@link Match}, and for computing per-player
 * career statistics derived from those records.
 */
@Service
@Transactional
public class PerformanceService {

    private final PerformanceRepository performanceRepository;
    private final PlayerRepository playerRepository;
    private final MatchRepository matchRepository;

    public PerformanceService(PerformanceRepository performanceRepository,
                               PlayerRepository playerRepository,
                               MatchRepository matchRepository) {
        this.performanceRepository = performanceRepository;
        this.playerRepository = playerRepository;
        this.matchRepository = matchRepository;
    }

    @Transactional(readOnly = true)
    public List<Performance> getAllPerformances() {
        return performanceRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Performance getPerformanceById(Long id) {
        return performanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Performance", id));
    }

    @Transactional(readOnly = true)
    public List<Performance> getPerformancesByPlayer(Long playerId) {
        if (!playerRepository.existsById(playerId)) {
            throw new ResourceNotFoundException("Player", playerId);
        }
        return performanceRepository.findByPlayerId(playerId);
    }

    @Transactional(readOnly = true)
    public List<Performance> getPerformancesByMatch(Long matchId) {
        if (!matchRepository.existsById(matchId)) {
            throw new ResourceNotFoundException("Match", matchId);
        }
        return performanceRepository.findByMatchId(matchId);
    }

    public Performance createPerformance(PerformanceRequest request) {
        Player player = playerRepository.findById(request.getPlayerId())
                .orElseThrow(() -> new ResourceNotFoundException("Player", request.getPlayerId()));

        Match match = matchRepository.findById(request.getMatchId())
                .orElseThrow(() -> new ResourceNotFoundException("Match", request.getMatchId()));

        if (performanceRepository.existsByPlayerIdAndMatchId(request.getPlayerId(), request.getMatchId())) {
            throw new DuplicateResourceException(
                    "A performance record already exists for player id " + request.getPlayerId()
                            + " in match id " + request.getMatchId());
        }

        validateBattingAndBowlingConsistency(request);

        Performance performance = new Performance();
        performance.setPlayer(player);
        performance.setMatch(match);
        mapRequestToEntity(request, performance);
        return performanceRepository.save(performance);
    }

    public Performance updatePerformance(Long id, PerformanceRequest request) {
        Performance performance = getPerformanceById(id);

        if (!performance.getPlayer().getId().equals(request.getPlayerId())
                || !performance.getMatch().getId().equals(request.getMatchId())) {

            Player player = playerRepository.findById(request.getPlayerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Player", request.getPlayerId()));
            Match match = matchRepository.findById(request.getMatchId())
                    .orElseThrow(() -> new ResourceNotFoundException("Match", request.getMatchId()));

            if (performanceRepository.existsByPlayerIdAndMatchId(request.getPlayerId(), request.getMatchId())) {
                throw new DuplicateResourceException(
                        "A performance record already exists for player id " + request.getPlayerId()
                                + " in match id " + request.getMatchId());
            }

            performance.setPlayer(player);
            performance.setMatch(match);
        }

        validateBattingAndBowlingConsistency(request);
        mapRequestToEntity(request, performance);
        return performanceRepository.save(performance);
    }

    public void deletePerformance(Long id) {
        Performance performance = getPerformanceById(id);
        performanceRepository.delete(performance);
    }

    /**
     * Computes aggregated career statistics for a given player based on
     * all of their performance records.
     */
    @Transactional(readOnly = true)
    public PlayerStatsResponse getPlayerStats(Long playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new ResourceNotFoundException("Player", playerId));

        long innings = performanceRepository.getInningsCountByPlayer(playerId);
        long totalRuns = performanceRepository.getTotalRunsByPlayer(playerId);
        long totalWickets = performanceRepository.getTotalWicketsByPlayer(playerId);
        long timesOut = performanceRepository.getTimesOutByPlayer(playerId);

        double battingAverage;
        if (timesOut == 0) {
            battingAverage = totalRuns;
        } else {
            battingAverage = Math.round((totalRuns * 100.0 / timesOut)) / 100.0;
        }

        return new PlayerStatsResponse(player.getId(), player.getName(), innings, totalRuns,
                totalWickets, timesOut, battingAverage);
    }

    /**
     * Returns the top N run-scorers across all recorded performances,
     * ordered by total runs in descending order.
     */
    @Transactional(readOnly = true)
    public List<PlayerStatsResponse> getTopRunScorers(int limit) {
        if (limit <= 0) {
            throw new IllegalArgumentException("limit must be greater than zero");
        }
        return playerRepository.findAll().stream()
                .map(player -> getPlayerStats(player.getId()))
                .sorted(Comparator.comparingLong(PlayerStatsResponse::getTotalRuns).reversed())
                .limit(limit)
                .toList();
    }

    /**
     * Returns the top N wicket-takers across all recorded performances,
     * ordered by total wickets in descending order.
     */
    @Transactional(readOnly = true)
    public List<PlayerStatsResponse> getTopWicketTakers(int limit) {
        if (limit <= 0) {
            throw new IllegalArgumentException("limit must be greater than zero");
        }
        return playerRepository.findAll().stream()
                .map(player -> getPlayerStats(player.getId()))
                .sorted(Comparator.comparingLong(PlayerStatsResponse::getTotalWickets).reversed())
                .limit(limit)
                .toList();
    }

    /**
     * Basic sanity check ensuring that if runs were scored, balls faced is
     * also provided (and vice versa for bowling figures).
     */
    private void validateBattingAndBowlingConsistency(PerformanceRequest request) {
        if (request.getRunsScored() != null && request.getRunsScored() > 0
                && (request.getBallsFaced() == null || request.getBallsFaced() == 0)) {
            throw new IllegalArgumentException("Balls faced must be greater than zero if runs were scored");
        }

        if (request.getWicketsTaken() != null && request.getWicketsTaken() > 0
                && (request.getOversBowled() == null || request.getOversBowled() == 0.0)) {
            throw new IllegalArgumentException("Overs bowled must be greater than zero if wickets were taken");
        }
    }

    private void mapRequestToEntity(PerformanceRequest request, Performance performance) {
        performance.setRunsScored(request.getRunsScored());
        performance.setBallsFaced(request.getBallsFaced());
        performance.setFours(request.getFours());
        performance.setSixes(request.getSixes());
        performance.setWasOut(request.isWasOut());
        performance.setOversBowled(request.getOversBowled());
        performance.setRunsConceded(request.getRunsConceded());
        performance.setWicketsTaken(request.getWicketsTaken());
        performance.setCatches(request.getCatches());
    }
}
