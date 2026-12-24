# Android NDK + Multi-Agent AI System (NetHunter-Aware)

**Educational / Authorized-Use Only**

This repository has evolved from a basic NDK starter into a foundation for a multi-agent AI system that can run on Android (with optional NetHunter / rooted environments) and maintain structured knowledge about Kali Linux tooling.

> **Important**: This project is designed for learning, authorized penetration testing on systems you own or have explicit permission to test, and research. It does not include exploit payloads, attack automation against third parties, or any functionality intended for unauthorized access.

## Vision

- Native performance layer via Android NDK (C/C++)
- Multi-agent orchestration (planner, researcher, executor, critic)
- Local LLM / on-device inference friendly architecture
- Structured knowledge base about Kali Linux tools and methodologies (high-level, educational)
- Clean integration points for NetHunter modules and chroot environments when running on authorized rooted devices

## Architecture Overview

```
┌─────────────────────────────────────────────────────┐
│                  Android App Layer                  │
│  (Kotlin / Jetpack Compose UI + Agent Controller)   │
└─────────────────────────┬───────────────────────────┘
                          │
┌─────────────────────────▼───────────────────────────┐
│              Agent Orchestration Core               │
│  Planner Agent │ Researcher │ Executor │ Critic     │
└─────────────────────────┬───────────────────────────┘
                          │
          ┌───────────────┼───────────────┐
          │               │               │
┌─────────▼─────┐ ┌───────▼──────┐ ┌──────▼──────────┐
│  Knowledge    │ │  Tool Router │ │  Native NDK     │
│  Base (Kali)  │ │  (Actions)   │ │  Performance    │
└───────────────┘ └──────────────┘ └─────────────────┘
```

### Agent Roles (Conceptual)

- **Planner**: Breaks high-level goals into steps
- **Researcher**: Queries the Kali knowledge base and local documentation
- **Executor**: Calls approved tools / NetHunter interfaces (only on authorized targets)
- **Critic**: Reviews plans and outputs for safety, completeness, and correctness

Agents communicate via structured messages (JSON or protobuf). The system is designed so that tool-calling is gated and logged.

## Repository Structure

```
├── README.md
├── docs/
│   ├── ARCHITECTURE.md
│   ├── KALI_KNOWLEDGE.md
│   ├── AGENT_DESIGN.md
│   └── GRADLE_SETUP.md
├── cpp/                    # NDK native layer
│   ├── CMakeLists.txt
│   └── native-lib.cpp
├── agents/                 # Agent interface definitions & examples
│   ├── Agent.kt
│   ├── PlannerAgent.kt
│   └── ToolRouter.kt
└── knowledge/
    └── kali_tools.json     # High-level educational descriptions
```

## Current Status

- Solid NDK foundation (CMake + JNI)
- Agent architecture sketched
- Educational Kali tool knowledge base started
- Clear separation between knowledge and execution

## Next Recommended Expansions

1. Local LLM integration (llama.cpp via NDK or Termux/Ollama bridge)
2. Persistent memory / vector store for agent context
3. NetHunter module communication interface (for authorized devices only)
4. Safety / authorization gates on every tool call
5. Full Jetpack Compose UI for agent interaction

## Legal & Ethical Note

This project must only be used on systems you own or have written authorization to test. Unauthorized access to computer systems is illegal. The maintainers and contributors assume no liability for misuse.

---

Built for learning and controlled environments.
