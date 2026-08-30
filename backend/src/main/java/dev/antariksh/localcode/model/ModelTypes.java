package dev.antariksh.localcode.model;
import java.time.Duration; import java.util.*;
public final class ModelTypes { private ModelTypes(){}
 public record ProviderHealth(boolean available,String message,Duration latency){}
 public record LocalModelInfo(String name,long size,Date modifiedAt,boolean likelyToolSupport){}
 public record ModelCapabilities(boolean toolCalling,boolean streaming,int contextWindow,String warning){}
 public record ChatMessage(String role,String content){}
 public record ToolDefinition(String name,String description,Map<String,Object> inputSchema){}
 public record AgentModelRequest(String requestId,String model,List<ChatMessage> messages,List<ToolDefinition> tools){}
 public record ToolCall(String id,String name,Map<String,Object> arguments){}
 public record AgentModelResponse(String content,List<ToolCall> toolCalls,long promptTokens,long completionTokens,Duration duration,String finishReason){}
}
