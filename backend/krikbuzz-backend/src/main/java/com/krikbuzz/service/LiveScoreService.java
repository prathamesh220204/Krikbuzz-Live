package com.krikbuzz.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.krikbuzz.dto.score.ScoreResponse;
import com.krikbuzz.entity.BallDelivery;
import com.krikbuzz.entity.CricketMatch;
import com.krikbuzz.repository.BallDeliveryRepository;
import com.krikbuzz.repository.CricketMatchRepository;

@Service
public class LiveScoreService {

    private final BallDeliveryRepository ballRepository;
    private final CricketMatchRepository matchRepository;

    public LiveScoreService(
            BallDeliveryRepository ballRepository,
            CricketMatchRepository matchRepository) {

        this.ballRepository = ballRepository;
        this.matchRepository = matchRepository;
    }

    public ScoreResponse getScore(Long matchId, Integer innings) {

        CricketMatch match = matchRepository.findById(matchId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Match not found"
                ));

        List<BallDelivery> balls = ballRepository
                .findByMatch_IdOrderBySeqAsc(matchId)
                .stream()
                .filter(ball -> ball.getInnings() != null
                        && ball.getInnings().equals(innings))
                .toList();

        int runs = 0;
        int wickets = 0;
        int extras = 0;
        int legalBalls = 0;

        for (BallDelivery ball : balls) {

            runs += ball.getRuns() == null ? 0 : ball.getRuns();

            extras += ball.getExtras() == null ? 0 : ball.getExtras();

            if (Boolean.TRUE.equals(ball.getWicket())) {
                wickets++;
            }

            if (!Boolean.FALSE.equals(ball.getLegalDelivery())) {
                legalBalls++;
            }
        }

        int totalRuns = runs + extras;

        String overs = (legalBalls / 6) + "." + (legalBalls % 6);

        return new ScoreResponse(
                match.getId(),
                match.getTeamA(),
                match.getTeamB(),
                innings,
                totalRuns,
                wickets,
                extras,
                legalBalls,
                overs,
                balls.size()
        );
    }
}