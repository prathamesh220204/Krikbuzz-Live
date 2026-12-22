
package com.krikbuzz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.krikbuzz.entity.CricketMatch;
import java.util.List;

public interface CricketMatchRepository
        extends JpaRepository<CricketMatch, Long> {

    List<CricketMatch> findByStatus(String status);
}
