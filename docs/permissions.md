# Permissions

Reads of ordinary files inside an authorized project are allowed for a task. Create, modify, Maven, Gradle, and controlled test operations ask every time by default. Protected files, deletion, arbitrary processes, network access, Git mutation, and out-of-workspace access are denied and cannot be overridden.

Approval views show the typed tool, risk, relative path or rendered command, workspace, timeout, reason, impact, and diff. Rejection is recorded and returned neutrally to the model; an identical rejected request must not prompt repeatedly. The UI exposes `ALLOW_ONCE`, `ALLOW_FOR_TASK`, and `ALLOW_FOR_PROJECT`; project-scoped grants should be selected sparingly. Removing project authorization preserves every project file and prevents new access until the canonical path is authorized again.
