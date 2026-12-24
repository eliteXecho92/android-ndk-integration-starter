# Kali Linux Knowledge Layer (Educational)

This layer stores structured, high-level information about tools commonly found in Kali Linux and similar distributions.

## Purpose

- Help agents and users **understand** what categories of tools exist
- Provide starting points for further reading (official docs, man pages, project sites)
- Support learning and authorized assessment workflows

## What it deliberately does **not** contain

- Step-by-step attack recipes against third-party systems
- Ready-to-run exploit code
- Instructions for unauthorized access

## Suggested Structure (JSON / structured data)

```json
{
  "categories": [
    {
      "name": "Information Gathering",
      "description": "Tools used to collect publicly available or network-visible information during authorized assessments.",
      "example_tools": ["nmap", "theHarvester", "recon-ng", "maltego"]
    },
    {
      "name": "Vulnerability Analysis",
      "description": "Tools that help identify potential weaknesses in systems the tester is authorized to examine.",
      "example_tools": ["nikto", "openvas", "lynis"]
    },
    {
      "name": "Web Application Analysis",
      "description": "Focused on web apps and APIs under authorized testing scope.",
      "example_tools": ["burpsuite", "owasp-zap", "sqlmap", "wfuzz"]
    }
  ],
  "tools": [
    {
      "name": "nmap",
      "category": "Information Gathering",
      "summary": "Network discovery and security auditing utility. Extremely widely used for host discovery, port scanning, and service detection on networks you are authorized to test.",
      "official_docs": "https://nmap.org/docs.html",
      "notes": "Always ensure you have permission before scanning any network."
    }
  ]
}
```

Agents should treat this data as reference material, not as executable attack plans.
