package com.pcb.analytics.repository;

import com.pcb.analytics.model.Match;
import com.pcb.analytics.model.MatchFormat;
import com.pcb.analytics.model.MatchResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {

    List<Match> findByFormat(MatchFormat format);

    List<Match> findByResult(MatchResult result);

    List<Match> findByOpponentContainingIgnoreCase(String opponent);

    List<Match> findByMatchDateBetween(LocalDate start, LocalDate end);
}
