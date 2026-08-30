# API

Implemented endpoints include health, model discovery and capabilities, project list/get/validate/authorize/permissions/removal, a bounded project tree (`GET /api/projects/{id}/tree`), task create/get/message/cancel/diff/summary, rollback preview and execution, SSE task events, pending approvals, and approve/reject decisions. The task summary contains recorded files read, task-owned file changes, controlled executions, warnings, and the bounded final diff.

Protected endpoints require `X-LocalCode-Token`; the same-origin UI bootstraps it from `GET /api/session-token`. EventSource supplies it as a narrowly handled query parameter because browser EventSource cannot set custom headers.

Errors use `{ errorCode, message, timestamp, requestId, validationFields? }` and never expose stack traces. State-changing API calls are intended for the same-origin UI and require the startup session token.
