package com.pcb.analytics.controller;

import com.pcb.analytics.dto.PlayerRequest;
import com.pcb.analytics.model.Player;
import com.pcb.analytics.model.PlayerRole;
import com.pcb.analytics.service.PlayerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST endpoints for managing Pakistan cricket team players.
 */
@RestController
@RequestMapping("/api/v1/players")
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    /**
     * Retrieves all players, optionally filtered by role, active status,
     * or a partial, case-insensitive name match.
     *
     * Examples:
     *  GET /api/v1/players
     *  GET /api/v1/players?role=BOWLER
     *  GET /api/v1/players?active=true
     *  GET /api/v1/players?name=babar
     */
    @GetMapping
    public ResponseEntity<List<Player>> getAllPlayers(
            @RequestParam(required = false) PlayerRole role,
            @RequestParam(required = false) Boolean active,
            @RequestParam(required = false) String name) {

        if (role != null) {
            return ResponseEntity.ok(playerService.getPlayersByRole(role));
        }
        if (active != null && active) {
            return ResponseEntity.ok(playerService.getActivePlayers());
        }
        if (name != null && !name.isBlank()) {
            return ResponseEntity.ok(playerService.searchPlayersByName(name));
        }
        return ResponseEntity.ok(playerService.getAllPlayers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Player> getPlayerById(@PathVariable Long id) {
        return ResponseEntity.ok(playerService.getPlayerById(id));
    }

    @PostMapping
    public ResponseEntity<Player> createPlayer(@Valid @RequestBody PlayerRequest request) {
        Player created = playerService.createPlayer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Player> updatePlayer(@PathVariable Long id,
                                                @Valid @RequestBody PlayerRequest request) {
        return ResponseEntity.ok(playerService.updatePlayer(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlayer(@PathVariable Long id) {
        playerService.deletePlayer(id);
        return ResponseEntity.noContent().build();
    }
}
