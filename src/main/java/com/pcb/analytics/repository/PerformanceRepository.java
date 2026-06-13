package com.pcb.analytics.repository;

import com.pcb.analytics.model.Performance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PerformanceRepository extends JpaRepository<Performance, Long> {

    List<Performance> findByPlayerId(Long playerId);

    List<Performance> findByMatchId(Long matchId);

    Optional<Performance> findByPlayerIdAndMatchId(Long playerId, Long matchId);

    boolean existsByPlayerIdAndMatchId(Long playerId, Long matchId);

    @Query("SELECT COALESCE(SUM(p.runsScored), 0) FROM Performance p WHERE p.player.id = :playerId")
    Long getTotalRunsByPlayer(@Param("playerId") Long playerId);

    @Query("SELECT COALESCE(SUM(p.wicketsTaken), 0) FROM Performance p WHERE p.player.id = :playerId")
    Long getTotalWicketsByPlayer(@Param("playerId") Long playerId);

    @Query("SELECT COUNT(p) FROM Performance p WHERE p.player.id = :playerId AND p.wasOut = true")
    Long getTimesOutByPlayer(@Param("playerId") Long playerId);

    @Query("SELECT COUNT(p) FROM Performance p WHERE p.player.id = :playerId")
    Long getInningsCountByPlayer(@Param("playerId") Long playerId);
}
