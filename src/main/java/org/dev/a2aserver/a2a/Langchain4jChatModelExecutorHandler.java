package org.dev.a2aserver.a2a;

import dev.langchain4j.model.chat.ChatModel;
import io.a2a.server.agentexecution.RequestContext;

@FunctionalInterface
public interface Langchain4jChatModelExecutorHandler {
    String execute(ChatModel chatModel,RequestContext requestContext);
}
