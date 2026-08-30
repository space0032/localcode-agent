package dev.antariksh.localcode.config;
import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;
@ConfigurationProperties("localcode") public record LocalCodeProperties(String ollamaUrl, Duration modelTimeout, Duration commandTimeout, int maxSteps, int maxToolResultBytes, int maxFileBytes, String snapshotKeyFile) {}
