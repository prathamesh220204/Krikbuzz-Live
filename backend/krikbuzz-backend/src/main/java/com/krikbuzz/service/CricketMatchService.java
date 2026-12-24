
package com.krikbuzz.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.krikbuzz.dto.match.MatchRequest;
import com.krikbuzz.dto.match.MatchResponse;
import com.krikbuzz.entity.CricketMatch;
import com.krikbuzz.repository.CricketMatchRepository;

@Service
public class CricketMatchService {

    private final CricketMatchRepository matchRepository;

    public CricketMatchService(
            CricketMatchRepository matchRepository) {

        this.matchRepository = matchRepository;
    }

    // Create a new match
    public MatchResponse createMatch(MatchRequest request) {

        CricketMatch match = new CricketMatch();

        match.setTeamA(request.teamA());
        match.setTeamB(request.teamB());
        match.setVenue(request.venue());
        match.setStatus(request.status());
        match.setStartTime(request.startTime());

        CricketMatch savedMatch =
                matchRepository.save(match);

        return convertToResponse(savedMatch);
    }

    // Get all matches
    public List<MatchResponse> getAllMatches() {

        return matchRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get match by ID
    public MatchResponse getMatchById(Long id) {

        CricketMatch match = matchRepository.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Match not found"
                    )
                );

        return convertToResponse(match);
    }

    // Get live matches
    public List<MatchResponse> getLiveMatches() {

        return matchRepository.findByStatus("LIVE")
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Update match
    public MatchResponse updateMatch(
            Long id, MatchRequest request) {

        CricketMatch match = matchRepository.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Match not found"
                    )
                );

        match.setTeamA(request.teamA());
        match.setTeamB(request.teamB());
        match.setVenue(request.venue());
        match.setStatus(request.status());
        match.setStartTime(request.startTime());

        CricketMatch updatedMatch =
                matchRepository.save(match);

        return convertToResponse(updatedMatch);
    }

    // Convert Entity into Response DTO
    private MatchResponse convertToResponse(
            CricketMatch match) {

        return new MatchResponse(
            match.getId(),
            match.getTeamA(),
            match.getTeamB(),
            match.getVenue(),
            match.getStatus(),
            match.getStartTime()
        );
    }
}
