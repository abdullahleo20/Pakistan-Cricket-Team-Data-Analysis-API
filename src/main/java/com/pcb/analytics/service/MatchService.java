package com.pcb.analytics.service;

import com.pcb.analytics.dto.MatchRequest;
import com.pcb.analytics.dto.TeamSummaryResponse;
import com.pcb.analytics.exception.ResourceNotFoundException;
import com.pcb.analytics.model.Match;
import com.pcb.analytics.model.MatchFormat;
import com.pcb.analytics.model.MatchResult;
import com.pcb.analytics.repository.MatchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Business logic for managing {@link Match} entities and computing
 * team-level summary statistics.
 */
@Service
@Transactional
public class MatchService {

    private final MatchRepository matchRepository;

    public MatchService(MatchRepository matchRepository) {
        this.matchRepository = matchRepository;
    }

    @Transactional(readOnly = true)
    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Match getMatchById(Long id) {
        return matchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Match", id));
    }

    @Transactional(readOnly = true)
    public List<Match> getMatchesByFormat(MatchFormat format) {
        return matchRepository.findByFormat(format);
    }

    @Transactional(readOnly = true)
    public List<Match> getMatchesByResult(MatchResult result) {
        return matchRepository.findByResult(result);
    }

    @Transactional(readOnly = true)
    public List<Match> searchMatchesByOpponent(String opponent) {
        return matchRepository.findByOpponentContainingIgnoreCase(opponent);
    }

    @Transactional(readOnly = true)
    public List<Match> getMatchesBetweenDates(LocalDate start, LocalDate end) {
        if (start.isAfter(end)) {
            throw new IllegalArgumentException("Start date must not be after end date");
        }
        return matchRepository.findByMatchDateBetween(start, end);
    }

    public Match createMatch(MatchRequest request) {
        Match match = new Match();
        mapRequestToEntity(request, match);
        return matchRepository.save(match);
    }

    public Match updateMatch(Long id, MatchRequest request) {
        Match match = getMatchById(id);
        mapRequestToEntity(request, match);
        return matchRepository.save(match);
    }

    public void deleteMatch(Long id) {
        Match match = getMatchById(id);
        matchRepository.delete(match);
    }

    @Transactional(readOnly = true)
    public TeamSummaryResponse getTeamSummary() {
        List<Match> matches = matchRepository.findAll();

        long total = matches.size();
        long wins = matches.stream().filter(m -> m.getResult() == MatchResult.WIN).count();
        long losses = matches.stream().filter(m -> m.getResult() == MatchResult.LOSS).count();
        long draws = matches.stream().filter(m -> m.getResult() == MatchResult.DRAW).count();
        long ties = matches.stream().filter(m -> m.getResult() == MatchResult.TIE).count();
        long noResults = matches.stream().filter(m -> m.getResult() == MatchResult.NO_RESULT).count();

        double winPercentage = total == 0 ? 0.0 : Math.round((wins * 10000.0 / total)) / 100.0;

        Map<String, Long> matchesByFormat = Arrays.stream(MatchFormat.values())
                .collect(Collectors.toMap(
                        Enum::name,
                        format -> matches.stream().filter(m -> m.getFormat() == format).count()
                ));

        return new TeamSummaryResponse(total, wins, losses, draws, ties, noResults, winPercentage, matchesByFormat);
    }

    private void mapRequestToEntity(MatchRequest request, Match match) {
        match.setOpponent(request.getOpponent());
        match.setVenue(request.getVenue());
        match.setMatchDate(request.getMatchDate());
        match.setFormat(request.getFormat());
        match.setResult(request.getResult());
        match.setPakistanScore(request.getPakistanScore());
        match.setOpponentScore(request.getOpponentScore());
    }
}
