
package com.krikbuzz.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.krikbuzz.dto.chat.ChatRequest;
import com.krikbuzz.dto.chat.ChatResponse;
import com.krikbuzz.service.ChatMessageService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/matches/{matchId}/chat")
public class ChatMessageController {

    private final ChatMessageService chatService;

    public ChatMessageController(ChatMessageService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ChatResponse sendMessage(
            @PathVariable Long matchId,
            @Valid @RequestBody ChatRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        return chatService.sendMessage(
                matchId,
                userDetails.getUsername(),
                request
        );
    }

    @GetMapping
    public List<ChatResponse> getChatHistory(
            @PathVariable Long matchId) {

        return chatService.getChatHistory(matchId);
    }
}
