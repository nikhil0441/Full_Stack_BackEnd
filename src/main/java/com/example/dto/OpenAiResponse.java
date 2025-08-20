package com.example.dto;

import java.util.List;

public record OpenAiResponse(List<Choice> choices) {
    public record Choice(Message message) {}
}
