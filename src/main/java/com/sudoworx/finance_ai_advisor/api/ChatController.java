package com.sudoworx.finance_ai_advisor.api;

import com.sudoworx.finance_ai_advisor.ai.CoordinatorAgent;
import com.sudoworx.finance_ai_advisor.ai.FinanceAgent;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final FinanceAgent financeAgent;
    private final ChatClient chatClient;

    public ChatController(FinanceAgent financeAgent, ChatClient.Builder chatClientBuilder) {
        this.financeAgent = financeAgent;
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/chat")
    public String generate(@RequestParam String prompt) {
        return chatClient.prompt()
                .user(prompt)
                .call().content();
    }

    @GetMapping("/think")
    public String think(@RequestParam String ticker) {
        return financeAgent.run(ticker);
    }
}
