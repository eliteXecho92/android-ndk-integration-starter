# System Architecture

## Goals

Create a modular multi-agent system that:

1. Runs primarily on Android
2. Uses native code (NDK) where performance matters
3. Maintains a structured knowledge base about security tooling (Kali-focused, educational)
4. Can interface with NetHunter / rooted environments when the user is operating on their own authorized hardware
5. Keeps a clear boundary between "knowing about tools" and "executing actions"

## Layers

### 1. Presentation Layer
- Jetpack Compose UI
- Chat-style or task-oriented interface with the agent system
- Status of running agents, tool calls, and safety gates

### 2. Agent Orchestration Layer
- Central controller that routes messages between agents
- Shared context / short-term memory
- Long-term memory interface (future: vector store)

### 3. Knowledge Layer
- Structured data about Kali Linux tools, categories, typical use cases, and documentation links
- Purely informational — no live exploit code or attack recipes

### 4. Tool / Action Layer
- Abstract tool interface
- Implementations can include:
  - Local device commands (authorized)
  - NetHunter module triggers (when available and authorized)
  - File system operations within the app sandbox or explicit user-granted paths
- Every tool call should be logged and subject to policy checks

### 5. Native Performance Layer (NDK)
- Heavy computation, inference helpers, or low-level interfaces
- Currently a minimal JNI example; expandable for llama.cpp bindings, crypto helpers, etc.

## Design Principles

- **Explicit authorization**: No silent execution of privileged actions
- **Observability**: All agent decisions and tool calls should be inspectable
- **Modularity**: Agents and tools can be added/removed without rewriting the core
- **Educational first**: Knowledge base prioritizes understanding over automation of attacks
