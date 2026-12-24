
package com.krikbuzz.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.krikbuzz.dto.match.MatchRequest;
import com.krikbuzz.dto.match.MatchResponse;
import com.krikbuzz.service.CricketMatchService;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    private final CricketMatchService matchService;

    public MatchController(
            CricketMatchService matchService) {

        this.matchService = matchService;
    }

    // Create Match
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MatchResponse createMatch(
            @Valid @RequestBody MatchRequest request) {

        return matchService.createMatch(request);
    }

    // Get All Matches
    @GetMapping
    public List<MatchResponse> getAllMatches() {

        return matchService.getAllMatches();
    }

    // Get Match By ID
    @GetMapping("/{id}")
    public MatchResponse getMatchById(
            @PathVariable Long id) {

        return matchService.getMatchById(id);
    }

    // Get Live Matches
    @GetMapping("/live")
    public List<MatchResponse> getLiveMatches() {

        return matchService.getLiveMatches();
    }

    // Update Match
    @PutMapping("/{id}")
    public MatchResponse updateMatch(
            @PathVariable Long id,
            @Valid @RequestBody MatchRequest request) {

        return matchService.updateMatch(id, request);
    }
}
