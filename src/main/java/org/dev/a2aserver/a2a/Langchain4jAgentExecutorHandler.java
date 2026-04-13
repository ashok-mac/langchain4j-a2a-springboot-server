package org.dev.a2aserver.a2a;

import dev.langchain4j.agentic.Agent;
import io.a2a.server.agentexecution.RequestContext;

@FunctionalInterface
public interface Langchain4jAgentExecutorHandler {
    String execute(RequestContext requestContext);
}
