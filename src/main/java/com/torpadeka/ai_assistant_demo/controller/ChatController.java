package com.torpadeka.ai_assistant_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.torpadeka.ai_assistant_demo.service.AIService;

@RestController
public class ChatController {

    private final AIService aiService;

    public ChatController(AIService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/joke")
    public AIService.JokeResponse joke(@RequestParam(required = false) String conversationId, @RequestParam String name,
            @RequestParam String topic, @RequestParam String voice) {
        
        // for this example project, the API assumes the requester will supply a sort of "conversationId"
        // so the service knows which chat memory to reference (e.g. frontend handling the chat id, etc.)
        return aiService.getJokeResponse(conversationId, name, topic, voice);
    }
}
