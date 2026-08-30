CREATE TABLE task_file_read (
  id TEXT PRIMARY KEY,
  session_id TEXT NOT NULL,
  relative_path TEXT NOT NULL,
  tool_name TEXT NOT NULL,
  read_at TEXT NOT NULL
);
CREATE INDEX idx_task_file_read_session ON task_file_read(session_id, read_at);
