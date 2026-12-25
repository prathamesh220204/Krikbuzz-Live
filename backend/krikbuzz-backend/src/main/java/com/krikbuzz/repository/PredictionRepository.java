package com.krikbuzz.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krikbuzz.entity.Prediction;

public interface PredictionRepository
        extends JpaRepository<Prediction, Long> {

    List<Prediction> findByMatch_Id(Long matchId);

    List<Prediction> findByUser_Id(Long userId);

    List<Prediction> findByUser_IdOrderByCreatedAtDesc(Long userId);

    boolean existsByUser_IdAndMatch_IdAndInningsAndOverNumber(
            Long userId,
            Long matchId,
            Integer innings,
            Integer overNumber
    );
}