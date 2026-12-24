package com.krikbuzz.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.krikbuzz.dto.ball.BallRequest;
import com.krikbuzz.dto.ball.BallResponse;
import com.krikbuzz.entity.BallDelivery;
import com.krikbuzz.entity.CricketMatch;
import com.krikbuzz.repository.BallDeliveryRepository;
import com.krikbuzz.repository.CricketMatchRepository;

@Service
public class BallDeliveryService {

    private final BallDeliveryRepository ballRepository;
    private final CricketMatchRepository matchRepository;

    public BallDeliveryService(
            BallDeliveryRepository ballRepository,
            CricketMatchRepository matchRepository) {

        this.ballRepository = ballRepository;
        this.matchRepository = matchRepository;
    }

    public BallResponse saveBall(Long matchId, BallRequest request) {

        CricketMatch match = matchRepository.findById(matchId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Match not found"
                ));

        boolean duplicate = ballRepository
                .findByMatch_IdOrderBySeqAsc(matchId)
                .stream()
                .anyMatch(ball -> ball.getSeq().equals(request.seq()));

        if (duplicate) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ball sequence already exists"
            );
        }

        BallDelivery ball = new BallDelivery();

        ball.setMatch(match);
        ball.setSeq(request.seq());
        ball.setInnings(request.innings());
        ball.setOverNumber(request.overNumber());
        ball.setBallNumber(request.ballNumber());
        ball.setBatter(request.batter());
        ball.setBowler(request.bowler());
        ball.setRuns(request.runs());
        ball.setExtras(request.extras());
        ball.setWicket(request.wicket());
        ball.setCommentary(request.commentary());
        
        ball.setLegalDelivery(
        	    request.legalDelivery() == null
        	        || request.legalDelivery()
        	);
        
        BallDelivery savedBall = ballRepository.save(ball);

        return convertToResponse(savedBall);
    }

    public List<BallResponse> getAllBalls(Long matchId) {

        if (!matchRepository.existsById(matchId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Match not found"
            );
        }

        return ballRepository
                .findByMatch_IdOrderBySeqAsc(matchId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public List<BallResponse> getBallsSince(
            Long matchId, Long since) {

        if (!matchRepository.existsById(matchId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Match not found"
            );
        }

        return ballRepository
                .findByMatch_IdAndSeqGreaterThanOrderBySeqAsc(
                        matchId, since
                )
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private BallResponse convertToResponse(BallDelivery ball) {

        return new BallResponse(
                ball.getId(),
                ball.getMatch().getId(),
                ball.getSeq(),
                ball.getInnings(),
                ball.getOverNumber(),
                ball.getBallNumber(),
                ball.getBatter(),
                ball.getBowler(),
                ball.getRuns(),
                ball.getExtras(),
                ball.getWicket(),
                ball.getCommentary(),
                ball.getCreatedAt(),
                ball.getLegalDelivery()
                
        );
    }
}