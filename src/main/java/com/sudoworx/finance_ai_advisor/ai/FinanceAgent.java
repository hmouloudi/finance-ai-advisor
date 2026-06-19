package com.sudoworx.finance_ai_advisor.ai;

import org.springaicommunity.agent.common.task.subagent.SubagentReference;
import org.springaicommunity.agent.common.task.subagent.SubagentType;
import org.springaicommunity.agent.tools.task.TaskTool;
import org.springaicommunity.agent.tools.task.claude.ClaudeSubagentReferences;
import org.springaicommunity.agent.tools.task.claude.ClaudeSubagentType;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinanceAgent {
    private final ChatClient.Builder chatClientBuilder;

    public FinanceAgent(ChatClient.Builder chatClientBuilder) {
        this.chatClientBuilder = chatClientBuilder;
    }

    public String run(String ticker) {
        AgentContext agentContext = new AgentContext(ticker);
        SubagentType claudeType = ClaudeSubagentType.builder()
                .chatClientBuilder("default", chatClientBuilder)
                //.skillsResources(skillPaths)
                //.braveApiKey(braveApiKey)
                .build();

        // Discover custom Claude agents from directory
        List<SubagentReference> refs =
                ClaudeSubagentReferences
                        .fromRootDirectory("/Users/hicham/Work/AI/finance-ai-advisor/src/main/resources/agents");

        // Register with TaskTool (built-in agents are added automatically)
        var taskTools = TaskTool.builder()
                .subagentTypes(claudeType)
                .subagentReferences(refs)
                .build();

        // Build main chat client with Task tools
        ChatClient chatClient = chatClientBuilder
                .defaultTools(taskTools)
                .build();

        // Run the Agentic Loop
        return chatClient
                .prompt().user(agentContext.toPrompt())
                .call()
                .content();

    }


}
