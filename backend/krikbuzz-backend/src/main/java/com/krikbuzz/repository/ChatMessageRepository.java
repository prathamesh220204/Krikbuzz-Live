
package com.krikbuzz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.krikbuzz.entity.ChatMessage;
import java.util.List;

public interface ChatMessageRepository
        extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage>
    findByMatch_IdOrderByCreatedAtAsc(Long matchId);
}
