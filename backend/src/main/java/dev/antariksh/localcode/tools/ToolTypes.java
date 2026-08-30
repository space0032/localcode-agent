package dev.antariksh.localcode.tools;
public final class ToolTypes { private ToolTypes(){} public enum RiskLevel { READ_ONLY,WRITE,EXECUTION,DESTRUCTIVE,NETWORK } public enum ToolStatus { REQUESTED,WAITING,APPROVED,REJECTED,EXECUTING,SUCCEEDED,FAILED } }
