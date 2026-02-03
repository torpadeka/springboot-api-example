package com.torpadeka.ai_assistant_demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.stereotype.Service;

@Service
public class AIService {

    ChatMemory chatMemory = MessageWindowChatMemory.builder().build();
    private final ChatClient chatClient;

    public record JokeResponse(
            String setup,
            String punchline) {
    }

    public AIService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }

    public JokeResponse getJokeResponse(String conversationId, String name, String topic, String voice) {

        String systemPromptTemplate = "You are an AI assistant talking to {name}.";
        String userPromptTemplate = "Tell me a joke about {topic} in the style of {voice}";

        return this.chatClient.prompt()
                .system(s -> s.text(systemPromptTemplate).param("name", name))
                .user(
                        u -> u
                                .text(userPromptTemplate)
                                .param("topic", topic)
                                .param("voice", topic))
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .entity(JokeResponse.class);
    }
}
