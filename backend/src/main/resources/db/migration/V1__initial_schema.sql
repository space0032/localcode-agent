CREATE TABLE project (id TEXT PRIMARY KEY, name TEXT NOT NULL, canonical_root TEXT NOT NULL UNIQUE, authorized_at TEXT NOT NULL, permission_settings TEXT NOT NULL, exclusions TEXT NOT NULL);
CREATE TABLE agent_session (id TEXT PRIMARY KEY, project_id TEXT NOT NULL, provider TEXT NOT NULL, model TEXT NOT NULL, state TEXT NOT NULL, started_at TEXT NOT NULL, completed_at TEXT, maximum_steps INTEGER NOT NULL, current_step INTEGER NOT NULL, FOREIGN KEY(project_id) REFERENCES project(id));
CREATE TABLE message (id TEXT PRIMARY KEY, session_id TEXT NOT NULL, role TEXT NOT NULL, content TEXT NOT NULL, created_at TEXT NOT NULL);
CREATE TABLE tool_call (id TEXT PRIMARY KEY, session_id TEXT NOT NULL, tool_name TEXT NOT NULL, sanitized_arguments TEXT NOT NULL, risk_level TEXT NOT NULL, status TEXT NOT NULL, created_at TEXT NOT NULL, completed_at TEXT);
CREATE TABLE approval (id TEXT PRIMARY KEY, tool_call_id TEXT NOT NULL, decision TEXT, scope TEXT, summary TEXT NOT NULL, payload TEXT NOT NULL, decided_at TEXT);
CREATE TABLE file_change (id TEXT PRIMARY KEY, session_id TEXT NOT NULL, relative_path TEXT NOT NULL, original_hash TEXT, new_hash TEXT, original_content BLOB, existed_before INTEGER NOT NULL, patch TEXT NOT NULL, applied_at TEXT NOT NULL, rolled_back_at TEXT);
CREATE TABLE audit_event (id TEXT PRIMARY KEY, session_id TEXT, event_type TEXT NOT NULL, sanitized_details TEXT NOT NULL, created_at TEXT NOT NULL);
CREATE INDEX idx_audit_session ON audit_event(session_id, created_at);
CREATE INDEX idx_approval_pending ON approval(decision);
