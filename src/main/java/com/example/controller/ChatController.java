package com.example.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "http://localhost:5174") // React port
public class ChatController {

    @Value("${openai.api.key}")
    private String openaiApiKey;

    @Value("${huggingface.api.key}")
    private String huggingFaceApiKey; // Hugging Face token

    private static final String OPENAI_URL = "https://api.openai.com/v1/chat/completions";
    private static final String HF_URL = "https://api-inference.huggingface.co/models/gpt2"; // free HF model

    @PostMapping
    public ResponseEntity<Map<String, String>> chat(@RequestBody Map<String, Object> body) {
        try {
            @SuppressWarnings("unchecked")
            List<Map<String, String>> messages = (List<Map<String, String>>) body.get("messages");

            Map<String, Object> request = new HashMap<>();
            request.put("model", "gpt-3.5-turbo");
            request.put("messages", messages);

            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<Map> response = restTemplate.postForEntity(
                    OPENAI_URL,
                    new org.springframework.http.HttpEntity<>(request, getOpenAIHeaders()),
                    Map.class
            );

            @SuppressWarnings("unchecked")
            Map<String, Object> choice = (Map<String, Object>) ((List<Object>) response.getBody().get("choices")).get(0);
            @SuppressWarnings("unchecked")
            Map<String, Object> message = (Map<String, Object>) choice.get("message");
            String reply = (String) message.get("content");

            return ResponseEntity.ok(Map.of("content", reply));

        } catch (HttpClientErrorException.TooManyRequests e) {
            System.err.println("OpenAI quota exceeded: " + e.getMessage());
            
            // Try Hugging Face fallback
            String hfReply = callHuggingFace(body);
            if (hfReply != null) return ResponseEntity.ok(Map.of("content", hfReply));

            // Otherwise dummy fallback
            return ResponseEntity.ok(Map.of("content", generateDummyReply(body)));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(Map.of("content", "Error: " + e.getMessage()));
        }
    }

    private org.springframework.http.HttpHeaders getOpenAIHeaders() {
        org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
        headers.set("Authorization", "Bearer " + openaiApiKey);
        headers.set("Content-Type", "application/json");
        return headers;
    }

    private org.springframework.http.HttpHeaders getHFHeaders() {
        org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
        headers.set("Authorization", "Bearer " + huggingFaceApiKey);
        headers.set("Content-Type", "application/json");
        return headers;
    }

    private String callHuggingFace(Map<String, Object> body) {
        try {
            @SuppressWarnings("unchecked")
            List<Map<String, String>> messages = (List<Map<String, String>>) body.get("messages");
            String userMessage = messages.get(messages.size() - 1).get("content");

            Map<String, Object> hfRequest = new HashMap<>();
            hfRequest.put("inputs", userMessage);

            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<Map> hfResponse = restTemplate.postForEntity(
                    HF_URL,
                    new org.springframework.http.HttpEntity<>(hfRequest, getHFHeaders()),
                    Map.class
            );

            Object result = hfResponse.getBody().get("generated_text");
            if (result != null) return result.toString();
            else return null;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // --- Dynamic dummy AI logic ---
    private String generateDummyReply(Map<String, Object> body) {
        @SuppressWarnings("unchecked")
        List<Map<String, String>> messages = (List<Map<String, String>>) body.get("messages");
        String userMessage = messages.get(messages.size() - 1).get("content").toLowerCase();

        if (userMessage.contains("hello") || userMessage.contains("hi")) {
            return "Hello! 🤖 How can I assist you today?";
        } else if (userMessage.contains("how are you")) {
            return "I'm just a bot, but I'm doing great! 😄";
        } else if (userMessage.contains("time")) {
            return "I can't check the real time, but it's always chat o'clock! 🕒";
        } else if (userMessage.contains("name")) {
            return "You can call me MiniBot! 🤖";
        } else if (userMessage.contains("help")) {
            return "Sure! Ask me anything and I'll try my best to answer.";
        } else {
            return "⚠️ OpenAI quota exceeded, but I'm still here! Ask me something else.";
        }
    }
}
