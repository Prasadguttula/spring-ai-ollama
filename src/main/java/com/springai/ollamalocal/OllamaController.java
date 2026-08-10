package com.springai.ollamalocal;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/ai-chatbot")
public class OllamaController {
    private ChatModel chatModel;
    private ChatClient chatClient;
    ChatMemory chatMemory = MessageWindowChatMemory.builder().build();
    public OllamaController(ChatClient.Builder builder) {
        this.chatClient = builder.defaultAdvisors(
                MessageChatMemoryAdvisor.builder(chatMemory)
                        .build()
        ).build();
//        this.chatClient = builder.build();
    }
    @GetMapping("/prompt/{message}")
    public String getPromptResponse(@PathVariable String message) {
        String userSessionId = "user-abc-123";
        String response = chatClient.prompt(message)
                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, userSessionId))
                .call()
                .content();;
        return response;
    }
}
