package com.example.ndkstarter.agents

/**
 * Simple example Planner agent.
 * In a full system this would call an LLM to decompose goals.
 */
class PlannerAgent : Agent {
    override val name = "Planner"
    override val role = "Breaks high-level goals into ordered steps and routes work to specialist agents."

    override suspend fun process(input: AgentMessage, context: AgentContext): AgentMessage {
        // Placeholder logic — replace with real LLM planning
        val plan = """
            High-level plan for: ${input.content}
            1. Research relevant knowledge (Researcher)
            2. Identify required tools (Researcher + KnowledgeBase)
            3. Request explicit user confirmation for any privileged action
            4. Execute only approved steps (Executor)
            5. Review results (Critic)
        """.trimIndent()

        return AgentMessage(
            from = name,
            to = "Orchestrator",
            type = MessageType.PLAN,
            content = plan
        )
    }
}
