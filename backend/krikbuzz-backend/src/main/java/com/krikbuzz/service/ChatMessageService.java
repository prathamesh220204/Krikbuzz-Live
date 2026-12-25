
package com.krikbuzz.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.krikbuzz.dto.chat.ChatRequest;
import com.krikbuzz.dto.chat.ChatResponse;
import com.krikbuzz.entity.AppUser;
import com.krikbuzz.entity.ChatMessage;
import com.krikbuzz.entity.CricketMatch;
import com.krikbuzz.repository.AppUserRepository;
import com.krikbuzz.repository.ChatMessageRepository;
import com.krikbuzz.repository.CricketMatchRepository;

@Service
public class ChatMessageService {

    private final ChatMessageRepository chatRepository;
    private final AppUserRepository userRepository;
    private final CricketMatchRepository matchRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatMessageService(
            ChatMessageRepository chatRepository,
            AppUserRepository userRepository,
            CricketMatchRepository matchRepository,
            SimpMessagingTemplate messagingTemplate) {

        this.chatRepository = chatRepository;
        this.userRepository = userRepository;
        this.matchRepository = matchRepository;
        this.messagingTemplate = messagingTemplate;
    }

    public ChatResponse sendMessage(
            Long matchId,
            String email,
            ChatRequest request) {

        AppUser user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        CricketMatch match = matchRepository.findById(matchId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Match not found"));

        ChatMessage chat = new ChatMessage();
        chat.setUser(user);
        chat.setMatch(match);
        chat.setMessage(request.message().trim());

        ChatMessage saved = chatRepository.save(chat);

        ChatResponse response = convertToResponse(saved);

        messagingTemplate.convertAndSend(
                "/topic/matches/" + matchId + "/chat",
                response
        );

        return response;
    }

    public List<ChatResponse> getChatHistory(Long matchId) {

        if (!matchRepository.existsById(matchId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Match not found");
        }

        return chatRepository
                .findByMatch_IdOrderByCreatedAtAsc(matchId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private ChatResponse convertToResponse(ChatMessage chat) {

        return new ChatResponse(
                chat.getId(),
                chat.getMatch().getId(),
                chat.getUser().getId(),
                chat.getUser().getUsername(),
                chat.getMessage(),
                chat.getCreatedAt()
        );
    }
}
