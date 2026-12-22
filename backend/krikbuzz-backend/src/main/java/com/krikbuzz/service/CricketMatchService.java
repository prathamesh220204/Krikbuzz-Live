
package com.krikbuzz.service;

import org.springframework.stereotype.Service;

import com.krikbuzz.entity.CricketMatch;
import com.krikbuzz.repository.CricketMatchRepository;

import java.util.List;

@Service
public class CricketMatchService {

    private final CricketMatchRepository matchRepository;

    public CricketMatchService(
            CricketMatchRepository matchRepository) {

        this.matchRepository = matchRepository;
    }

    public List<CricketMatch> getAllMatches() {

        return matchRepository.findAll();
    }

    public CricketMatch getMatchById(Long id) {

        return matchRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Match not found")
                );
    }

    public List<CricketMatch> getLiveMatches() {

        return matchRepository.findByStatus("LIVE");
    }

    public CricketMatch saveMatch(CricketMatch match) {

        return matchRepository.save(match);
    }
}
