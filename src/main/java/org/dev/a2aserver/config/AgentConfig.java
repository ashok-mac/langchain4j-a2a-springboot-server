package org.dev.a2aserver.config;


import dev.langchain4j.agentic.Agent;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;
import io.a2a.server.agentexecution.AgentExecutor;
import io.a2a.spec.AgentCapabilities;
import io.a2a.spec.AgentCard;
import org.dev.a2aserver.a2a.Langchain4jAgentExecutor;
import org.dev.a2aserver.a2a.Langchain4jChatModelExecutor;
import org.dev.a2aserver.agents.GeneralQAAgent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

import static org.dev.a2aserver.a2a.Langchain4jAgentExecutor.extractTextFromMessage;

@Configuration
public class AgentConfig {


    @Bean
    public AgentCard  agentCard(@Value("${server.port}") int port, @Value("${server.servlet.context-path}") String contextPath) {
        return new AgentCard.Builder()
                .description("Agent")
                .name("Agent")
                .version("1.0.0")
                .url("http://127.0.0.1:" + port + contextPath + "/")
                .capabilities(new AgentCapabilities.Builder()
                        .streaming(false)
                        .build())
                .skills(List.of())
                .defaultInputModes(List.of("text"))
                .defaultOutputModes(List.of("text"))
                .protocolVersion("1.0")
                .build();
    }

//    @Bean
//    public AgentExecutor agentExecutor(ChatModel chatModel) {
//        return new Langchain4jChatModelExecutor(chatModel,(chat, requestContext)->{
//            String userMessage = Langchain4jChatModelExecutor.extractTextFromMessage(requestContext.getMessage());
//            return chat.chat(userMessage);
//        });
//    }
    @Bean
    public AgentExecutor agentExecutor(ChatModel chatModel) {

        GeneralQAAgent generalQAAgent = AgenticServices
                .agentBuilder(GeneralQAAgent.class)
                .outputKey("answer")
                .chatModel(chatModel)
                .build();
        return new Langchain4jAgentExecutor((requestContext) -> {
            String userMessage = extractTextFromMessage(requestContext.getMessage());
            return generalQAAgent.answer(userMessage);
        });

    }
}
