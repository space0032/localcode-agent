# Threat model

| Threat | Control |
|---|---|
| Prompt injection in source | Repository text is untrusted data; capabilities are enforced in Java, never by prompt alone. |
| Traversal / Windows path variants | Absolute, drive-qualified, encoded, normalized escapes, and mixed separators are rejected. |
| Symlink or junction escape | Existing ancestors and targets are resolved to real paths beneath the canonical root. |
| Command injection | No arbitrary shell API exists; typed operations build fixed argument arrays and validate test identifiers. Windows `.cmd` wrappers use only an application-built fixed launcher and never accept model-provided shell text. |
| Malicious repository content | Bounded walking/reading, binary rejection, exclusions, timeouts, and no automatic script trust beyond approved wrappers. |
| Secret exposure | Credential patterns and sensitive directories are unconditional denials; logs sanitize secret-like values. |
| Localhost API attack | Loopback binding, strict origin checking, restrictive headers, and a random session-token mechanism. |
| Unauthorized network exposure | Loopback default and no network tool. Ollama defaults to loopback. |
| Model hallucination | Claims are not authority; only successful tool results establish reads, writes, and tests. |
| Stale writes | Expected SHA-256 is checked before proposal and again after approval. |
| Destructive Git | Commit, push, reset, stash, checkout, and branch switching have no tool implementation. |

Residual risks include local malware with the same user privileges (which can access both the database and local encryption key), platform-specific junction behavior needing broader test coverage, and malicious build logic after a user approves a build.
