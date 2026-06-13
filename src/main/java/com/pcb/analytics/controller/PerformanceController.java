package com.pcb.analytics.controller;

import com.pcb.analytics.dto.PerformanceRequest;
import com.pcb.analytics.dto.PlayerStatsResponse;
import com.pcb.analytics.model.Performance;
import com.pcb.analytics.service.PerformanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST endpoints for managing player performance records, and for
 * deriving player and team-level analysis from those records.
 */
@RestController
@RequestMapping("/api/v1/performances")
public class PerformanceController {

    private final PerformanceService performanceService;

    public PerformanceController(PerformanceService performanceService) {
        this.performanceService = performanceService;
    }

    /**
     * Retrieves all performance records, optionally filtered by player or match.
     *
     * Examples:
     *  GET /api/v1/performances
     *  GET /api/v1/performances?playerId=1
     *  GET /api/v1/performances?matchId=2
     */
    @GetMapping
    public ResponseEntity<List<Performance>> getAllPerformances(
            @RequestParam(required = false) Long playerId,
            @RequestParam(required = false) Long matchId) {

        if (playerId != null) {
            return ResponseEntity.ok(performanceService.getPerformancesByPlayer(playerId));
        }
        if (matchId != null) {
            return ResponseEntity.ok(performanceService.getPerformancesByMatch(matchId));
        }
        return ResponseEntity.ok(performanceService.getAllPerformances());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Performance> getPerformanceById(@PathVariable Long id) {
        return ResponseEntity.ok(performanceService.getPerformanceById(id));
    }

    @PostMapping
    public ResponseEntity<Performance> createPerformance(@Valid @RequestBody PerformanceRequest request) {
        Performance created = performanceService.createPerformance(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Performance> updatePerformance(@PathVariable Long id,
                                                           @Valid @RequestBody PerformanceRequest request) {
        return ResponseEntity.ok(performanceService.updatePerformance(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerformance(@PathVariable Long id) {
        performanceService.deletePerformance(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Returns aggregated career statistics for a single player:
     * innings played, total runs, total wickets, times out and batting average.
     *
     * GET /api/v1/performances/stats/player/{playerId}
     */
    @GetMapping("/stats/player/{playerId}")
    public ResponseEntity<PlayerStatsResponse> getPlayerStats(@PathVariable Long playerId) {
        return ResponseEntity.ok(performanceService.getPlayerStats(playerId));
    }

    /**
     * Returns the top run-scorers across the whole squad.
     *
     * GET /api/v1/performances/stats/top-run-scorers?limit=5
     */
    @GetMapping("/stats/top-run-scorers")
    public ResponseEntity<List<PlayerStatsResponse>> getTopRunScorers(
            @RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(performanceService.getTopRunScorers(limit));
    }

    /**
     * Returns the top wicket-takers across the whole squad.
     *
     * GET /api/v1/performances/stats/top-wicket-takers?limit=5
     */
    @GetMapping("/stats/top-wicket-takers")
    public ResponseEntity<List<PlayerStatsResponse>> getTopWicketTakers(
            @RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(performanceService.getTopWicketTakers(limit));
    }
}
