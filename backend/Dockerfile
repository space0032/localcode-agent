# syntax=docker/dockerfile:1.7
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY frontend/ ./frontend/
COPY backend/pom.xml ./backend/pom.xml
COPY backend/src ./backend/src
WORKDIR /build/backend
RUN --mount=type=cache,target=/root/.m2 mvn -DskipTests package

FROM gradle:8.14.3-jdk21
USER root
COPY --from=build /usr/share/maven /usr/share/maven
RUN groupadd --system --gid 10001 localcode \
    && useradd --system --uid 10001 --gid localcode --home-dir /app localcode \
    && mkdir -p /app /data /workspace \
    && chown -R localcode:localcode /app /data /workspace
WORKDIR /app
COPY --from=build --chown=localcode:localcode /build/backend/target/localcode-agent-0.1.0.jar app.jar
USER localcode
ENV SERVER_ADDRESS=0.0.0.0 \
    LOCALCODE_DB=/data/localcode.db \
    LOCALCODE_SNAPSHOT_KEY_FILE=/data/localcode.snapshot.key \
    OLLAMA_BASE_URL=http://host.docker.internal:11434 \
    PATH=/usr/share/maven/bin:${PATH}
EXPOSE 8787
HEALTHCHECK --interval=15s --timeout=5s --start-period=30s --retries=5 CMD curl --fail --silent http://127.0.0.1:8787/api/health || exit 1
ENTRYPOINT ["java","-jar","/app/app.jar"]
