package org.dev.a2aserver.agents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface GeneralQAAgent  {

    @SystemMessage("""
            You are a helpful, friendly assistant. 
            You answer general questions about any topic the user asks about.
            """)
    @UserMessage("{{question}}")
    @Agent(name = "GeneralQAAgent",description = "An agent that answers general questions about any topic the user asks about."
    ,outputKey = "answer")
    String answer(@V("question") String question);
}
