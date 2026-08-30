# LocalCode Agent

LocalCode Agent is a local-first coding-agent host. Ollama reasons; this Java application validates every path and operation, owns all filesystem and process access, pauses risky operations for approval, and records an audit trail.

> MVP status: the provider, persisted agent loop, workspace authorization, secure tools, approval workflow, atomic edits, controlled builds, task rollback, audit events, SSE activity, Monaco review UI, persistence, and local API controls are implemented. Review the known limitations before using it on valuable projects.

## Screenshots

Screenshot placeholders are retained until visual release assets are captured.

## Architecture

The React/Vite UI calls a loopback-only Spring Boot API. `LocalModelProvider` isolates the Ollama adapter. Tools are typed and classified by risk. `SecurePathResolver` and `SensitiveFilePolicy` are mandatory filesystem gates. SQLite/Flyway holds projects, sessions, approvals, file changes, and sanitized audit events. See [architecture](docs/architecture.md).

## Requirements and Ollama

- Java 21+
- Maven 3.9+
- Node 22+ and npm 10+
- [Ollama](https://ollama.com/download)

```powershell
ollama serve
ollama pull qwen2.5-coder:7b
```

Models are never downloaded silently.

## Development

```powershell
cd frontend
npm install
npm run dev
```

In another terminal:

```powershell
cd backend
mvn spring-boot:run
```

Or run `powershell -ExecutionPolicy Bypass -File scripts/start-dev.ps1`.

## Docker Compose

The container deployment runs the React UI in nginx and Spring Boot as a separate internal service. Only nginx is published, and it is bound to host loopback at `127.0.0.1:8080`. The backend is reachable only from the Compose network. Ollama continues running on the host and is reached through `host.docker.internal`; it is not included, downloaded, or published by Compose.

Choose the single host project directory that will be visible to LocalCode Agent, then build and start both containers:

```powershell
$env:LOCALCODE_WORKSPACE = (Resolve-Path "C:\path\to\your\project").Path
docker compose up --build -d
docker compose ps
```

Open `http://127.0.0.1:8080` and authorize `/workspace` in the Projects screen. The bind mount is the only host project path visible inside the backend container. SQLite data and the snapshot encryption key are stored together in the named `localcode-data` volume.

Stop the application without deleting persistent data:

```powershell
docker compose down
```

To view logs:

```powershell
docker compose logs -f backend frontend
```

Do not use `docker compose down -v` unless you intentionally want to delete LocalCode Agent's database and snapshot key. Docker Desktop normally makes host Ollama available through `host.docker.internal`. On native Linux, confirm the host service is reachable from containers while keeping port 11434 restricted by the host firewall.

## Test and production build

```powershell
cd backend
mvn test
mvn clean package
java -jar target/localcode-agent-0.1.0.jar
```

The Maven build installs a pinned Node/npm toolchain, runs `npm ci`, builds the UI, and packages it into the executable JAR. The service listens only on `127.0.0.1:8787`. Set `LOCALCODE_DB` to choose the SQLite file and `OLLAMA_BASE_URL` only for another loopback Ollama address.

## Permission and security model

Ordinary authorized reads may run within a task. Writes and builds require explicit approval. Protected files, deletion, arbitrary shell, network tools, Git commit/push/reset, and access outside the canonical workspace are unconditionally denied. Source files are untrusted: prompt text cannot grant capabilities. See [permissions](docs/permissions.md) and [threat model](docs/threat-model.md).

## Troubleshooting

- “Ollama offline”: run `ollama serve` and confirm `http://127.0.0.1:11434/api/tags`.
- No models: run `ollama pull qwen2.5-coder:7b`.
- Workspace rejected: select a narrow project folder, not a drive, home, Windows, Program Files, or AppData directory.
- Port conflict: stop the process on 8787; public binding is intentionally unsupported.

## Known limitations and roadmap

Rollback snapshots are AES-256-GCM encrypted before SQLite persistence. A local key is generated in `localcode.snapshot.key`; back it up with the database and keep both private. In-flight Ollama requests support immediate cancellation. Command output is delivered as a bounded completed result rather than line-by-line streaming. Text editing supports validated UTF-8 source files; other encodings are rejected rather than rewritten. Windows junction behavior needs broader platform-matrix coverage, and full real-model agent acceptance remains manual. The npm dependency scan currently reports one low and one moderate development-tree advisory.

On Windows, approved Maven/Gradle wrapper operations use a fixed `cmd.exe /d /s /c` launcher because wrapper files are `.cmd`; neither the model nor user can supply shell text or operators.

Next: add command-output streaming, an actual Gradle execution test, a platform junction test matrix, and optional real-Ollama task tests. Future llama.cpp and LM Studio providers can implement the existing interfaces without changing orchestration.
