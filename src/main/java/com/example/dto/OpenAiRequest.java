package com.example.dto;

import java.util.List;

public record OpenAiRequest(String model, List<Message> messages) {}
