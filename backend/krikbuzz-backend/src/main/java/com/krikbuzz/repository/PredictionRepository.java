
package com.krikbuzz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.krikbuzz.entity.Prediction;
import java.util.List;

public interface PredictionRepository
        extends JpaRepository<Prediction, Long> {

    List<Prediction> findByMatch_Id(Long matchId);

    List<Prediction> findByUser_Id(Long userId);
}
