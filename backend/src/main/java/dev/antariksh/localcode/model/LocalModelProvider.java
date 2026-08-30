package dev.antariksh.localcode.model;
import java.util.List; import dev.antariksh.localcode.model.ModelTypes.*;
public interface LocalModelProvider { String providerId(); ProviderHealth health(); List<LocalModelInfo> listModels(); ModelCapabilities getCapabilities(String modelName); AgentModelResponse chat(AgentModelRequest request); default void cancel(String requestId){} }
