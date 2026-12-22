
package com.krikbuzz.service;

import org.springframework.stereotype.Service;

import com.krikbuzz.entity.BallDelivery;
import com.krikbuzz.repository.BallDeliveryRepository;

import java.util.List;

@Service
public class BallDeliveryService {

    private final BallDeliveryRepository ballRepository;

    public BallDeliveryService(
            BallDeliveryRepository ballRepository) {

        this.ballRepository = ballRepository;
    }

    public List<BallDelivery> getBallsSince(
            Long matchId, Long since) {

        return ballRepository
                .findByMatch_IdAndSeqGreaterThanOrderBySeqAsc(
                    matchId, since
                );
    }

    public BallDelivery saveBall(BallDelivery ball) {

        return ballRepository.save(ball);
    }
}
