# Agent Design

## Core Agent Interface (Conceptual)

```kotlin
interface Agent {
    val name: String
    val role: String
    suspend fun process(input: AgentMessage, context: AgentContext): AgentMessage
}

data class AgentMessage(
    val from: String,
    val to: String,
    val type: MessageType, // PLAN, RESEARCH, EXECUTE, CRITIQUE, RESULT, ERROR
    val content: String,
    val metadata: Map<String, Any> = emptyMap()
)

data class AgentContext(
    val sessionId: String,
    val shortTermMemory: MutableList<AgentMessage>,
    val knowledge: KnowledgeBase,
    val toolRouter: ToolRouter
)
```

## Suggested Agents

### PlannerAgent
- Receives high-level user goals
- Decomposes them into ordered steps
- Decides which specialist agent should handle each step

### ResearcherAgent
- Queries the Kali knowledge base
- Summarizes relevant tools, categories, and documentation
- Does **not** execute anything

### ExecutorAgent
- Receives approved plans
- Calls tools through the ToolRouter
- Only operates on explicitly authorized targets / local resources

### CriticAgent
- Reviews plans and results
- Checks for missing steps, unsafe assumptions, or incomplete information
- Can send work back to Planner or Researcher

## Tool Router

The ToolRouter is the single gateway for any side-effecting action. It should:

- Validate that the requested tool is allowed in the current context
- Log the call
- Enforce any user-configured policies (e.g., "only local files", "require confirmation")

This keeps the agents themselves relatively pure and makes auditing easier.
