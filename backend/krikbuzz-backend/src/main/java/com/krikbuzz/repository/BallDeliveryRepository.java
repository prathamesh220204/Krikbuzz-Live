
package com.krikbuzz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.krikbuzz.entity.BallDelivery;
import java.util.List;

public interface BallDeliveryRepository
        extends JpaRepository<BallDelivery, Long> {

    List<BallDelivery>
    findByMatch_IdAndSeqGreaterThanOrderBySeqAsc(
        Long matchId,
        Long seq
    );
    
    List<BallDelivery> findByMatch_IdOrderBySeqAsc(Long matchId);
}
