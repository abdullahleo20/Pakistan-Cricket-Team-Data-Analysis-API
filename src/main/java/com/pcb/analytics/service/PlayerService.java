package com.pcb.analytics.service;

import com.pcb.analytics.dto.PlayerRequest;
import com.pcb.analytics.exception.DuplicateResourceException;
import com.pcb.analytics.exception.ResourceNotFoundException;
import com.pcb.analytics.model.Player;
import com.pcb.analytics.model.PlayerRole;
import com.pcb.analytics.repository.PlayerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Business logic for managing {@link Player} entities.
 */
@Service
@Transactional
public class PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Transactional(readOnly = true)
    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Player getPlayerById(Long id) {
        return playerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Player", id));
    }

    @Transactional(readOnly = true)
    public List<Player> getPlayersByRole(PlayerRole role) {
        return playerRepository.findByRole(role);
    }

    @Transactional(readOnly = true)
    public List<Player> getActivePlayers() {
        return playerRepository.findByActive(true);
    }

    @Transactional(readOnly = true)
    public List<Player> searchPlayersByName(String name) {
        return playerRepository.findByNameContainingIgnoreCase(name);
    }

    public Player createPlayer(PlayerRequest request) {
        if (playerRepository.existsByJerseyNumber(request.getJerseyNumber())) {
            throw new DuplicateResourceException(
                    "A player with jersey number " + request.getJerseyNumber() + " already exists");
        }

        Player player = new Player();
        mapRequestToEntity(request, player);
        return playerRepository.save(player);
    }

    public Player updatePlayer(Long id, PlayerRequest request) {
        Player player = getPlayerById(id);

        if (playerRepository.existsByJerseyNumberAndIdNot(request.getJerseyNumber(), id)) {
            throw new DuplicateResourceException(
                    "A player with jersey number " + request.getJerseyNumber() + " already exists");
        }

        mapRequestToEntity(request, player);
        return playerRepository.save(player);
    }

    public void deletePlayer(Long id) {
        Player player = getPlayerById(id);
        playerRepository.delete(player);
    }

    private void mapRequestToEntity(PlayerRequest request, Player player) {
        player.setName(request.getName());
        player.setRole(request.getRole());
        player.setBattingStyle(request.getBattingStyle());
        player.setBowlingStyle(request.getBowlingStyle());
        player.setDateOfBirth(request.getDateOfBirth());
        player.setJerseyNumber(request.getJerseyNumber());
        player.setActive(request.isActive());
    }
}
