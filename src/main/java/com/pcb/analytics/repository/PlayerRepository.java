package com.pcb.analytics.repository;

import com.pcb.analytics.model.Player;
import com.pcb.analytics.model.PlayerRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {

    List<Player> findByRole(PlayerRole role);

    List<Player> findByActive(boolean active);

    List<Player> findByNameContainingIgnoreCase(String name);

    boolean existsByJerseyNumber(Integer jerseyNumber);

    boolean existsByJerseyNumberAndIdNot(Integer jerseyNumber, @Param("id") Long id);
}
