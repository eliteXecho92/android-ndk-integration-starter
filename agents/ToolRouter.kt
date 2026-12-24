package com.example.ndkstarter.agents

/**
 * Central gateway for any side-effecting action.
 * All tool use should go through here so it can be logged, gated, and audited.
 */
class DefaultToolRouter : ToolRouter {

    private val allowedTools = setOf(
        "local_file_read",
        "local_file_list",
        "knowledge_search",
        // Add more only when you have clear authorization model
    )

    override suspend fun invoke(toolName: String, args: Map<String, Any>): ToolResult {
        if (toolName !in allowedTools) {
            return ToolResult(
                success = false,
                output = "",
                error = "Tool '$toolName' is not in the allowed set for this context."
            )
        }

        // Placeholder implementations
        return when (toolName) {
            "knowledge_search" -> {
                val query = args["query"] as? String ?: ""
                ToolResult(success = true, output = "Search results for: $query (wire to KnowledgeBase)")
            }
            else -> ToolResult(
                success = false,
                output = "",
                error = "Tool '$toolName' not yet implemented"
            )
        }
    }
}
