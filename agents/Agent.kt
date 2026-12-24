package com.example.ndkstarter.agents

/**
 * Core agent abstractions for the multi-agent system.
 * This is a starting skeleton — expand with real LLM backends, memory, etc.
 */

enum class MessageType {
    PLAN, RESEARCH, EXECUTE, CRITIQUE, RESULT, ERROR, USER
}

data class AgentMessage(
    val from: String,
    val to: String,
    val type: MessageType,
    val content: String,
    val metadata: Map<String, Any> = emptyMap()
)

interface Agent {
    val name: String
    val role: String

    suspend fun process(input: AgentMessage, context: AgentContext): AgentMessage
}

data class AgentContext(
    val sessionId: String,
    val shortTermMemory: MutableList<AgentMessage> = mutableListOf(),
    val knowledge: KnowledgeBase,
    val toolRouter: ToolRouter
)

interface KnowledgeBase {
    fun search(query: String): List<KnowledgeItem>
    fun getTool(name: String): KnowledgeItem?
}

data class KnowledgeItem(
    val name: String,
    val category: String,
    val summary: String,
    val docsUrl: String? = null
)

interface ToolRouter {
    suspend fun invoke(toolName: String, args: Map<String, Any>): ToolResult
}

data class ToolResult(
    val success: Boolean,
    val output: String,
    val error: String? = null
)
