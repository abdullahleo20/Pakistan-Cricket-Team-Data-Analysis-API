package com.pcb.analytics.controller;

import com.pcb.analytics.dto.MatchRequest;
import com.pcb.analytics.dto.TeamSummaryResponse;
import com.pcb.analytics.model.Match;
import com.pcb.analytics.model.MatchFormat;
import com.pcb.analytics.model.MatchResult;
import com.pcb.analytics.service.MatchService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * REST endpoints for managing matches played by the Pakistan cricket team.
 */
@RestController
@RequestMapping("/api/v1/matches")
public class MatchController {

    private final MatchService matchService;

    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }

    /**
     * Retrieves all matches, optionally filtered by format, result,
     * opponent name, or a date range.
     *
     * Examples:
     *  GET /api/v1/matches
     *  GET /api/v1/matches?format=ODI
     *  GET /api/v1/matches?result=WIN
     *  GET /api/v1/matches?opponent=india
     *  GET /api/v1/matches?startDate=2024-01-01&endDate=2024-12-31
     */
    @GetMapping
    public ResponseEntity<List<Match>> getAllMatches(
            @RequestParam(required = false) MatchFormat format,
            @RequestParam(required = false) MatchResult result,
            @RequestParam(required = false) String opponent,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        if (format != null) {
            return ResponseEntity.ok(matchService.getMatchesByFormat(format));
        }
        if (result != null) {
            return ResponseEntity.ok(matchService.getMatchesByResult(result));
        }
        if (opponent != null && !opponent.isBlank()) {
            return ResponseEntity.ok(matchService.searchMatchesByOpponent(opponent));
        }
        if (startDate != null && endDate != null) {
            return ResponseEntity.ok(matchService.getMatchesBetweenDates(startDate, endDate));
        }
        return ResponseEntity.ok(matchService.getAllMatches());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Match> getMatchById(@PathVariable Long id) {
        return ResponseEntity.ok(matchService.getMatchById(id));
    }

    @PostMapping
    public ResponseEntity<Match> createMatch(@Valid @RequestBody MatchRequest request) {
        Match created = matchService.createMatch(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Match> updateMatch(@PathVariable Long id,
                                              @Valid @RequestBody MatchRequest request) {
        return ResponseEntity.ok(matchService.updateMatch(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMatch(@PathVariable Long id) {
        matchService.deleteMatch(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Returns overall team statistics: total matches, wins/losses/draws/ties,
     * win percentage, and a breakdown of matches by format.
     *
     * GET /api/v1/matches/summary
     */
    @GetMapping("/summary")
    public ResponseEntity<TeamSummaryResponse> getTeamSummary() {
        return ResponseEntity.ok(matchService.getTeamSummary());
    }
}
