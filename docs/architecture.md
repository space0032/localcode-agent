# Architecture

The browser talks only to Spring Boot on loopback. Controllers translate HTTP; services own policy. `OllamaModelProvider` implements the provider-neutral `LocalModelProvider`. Model tool requests pass through `ToolRegistry`, risk policy, permission handling, and `ToolExecutor`. Every file path passes through canonical workspace resolution and protected-file filtering. Writes use hash preconditions, in-memory exact replacements, a review diff, a snapshot, a second hash check, and same-directory atomic replacement. Controlled commands are constructed by Java—never parsed from model-provided shell text—and execute in the workspace with a minimal environment, timeout, cancellation, and bounded output. SQLite/Flyway persists authorization and auditable state. React consumes REST and, in the completed workflow, SSE events.

Provider adapters may be added without changing orchestration. Tool definitions similarly separate schema, risk, policy, validation, and execution.

SQLite/Flyway also records task file-read evidence used by the final task summary. The UI obtains project trees through a bounded endpoint rather than receiving an unrestricted recursive listing. On Windows, approved Maven/Gradle `.cmd` wrappers use a fixed operating-system launcher; executable names and arguments remain application-controlled and no model-provided shell text is accepted.

Original file bytes used for rollback are encrypted with AES-256-GCM before persistence. The key is generated locally, stored separately from SQLite, and can be relocated with `LOCALCODE_SNAPSHOT_KEY_FILE`. Each Ollama chat request carries its task identifier so cancellation can cancel the matching asynchronous HTTP request.
