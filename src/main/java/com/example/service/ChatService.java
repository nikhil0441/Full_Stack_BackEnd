package com.example.service;

import org.springframework.stereotype.Service;
import com.example.repository.ChatMessageRepository;
import com.example.model.ChatMessage;

@Service
public class ChatService {

    private final ChatMessageRepository chatMessageRepository;

    public ChatService(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    public ChatMessage saveMessage(String role, String content) {
        ChatMessage msg = new ChatMessage(role, content);
        return chatMessageRepository.save(msg);
    }
}
