package dev.antariksh.localcode.permission;
import dev.antariksh.localcode.tools.ToolTypes.RiskLevel; import org.springframework.stereotype.Service;
@Service public class PolicyEngine { public record Result(boolean allowed,boolean approvalRequired,String reason){} public Result evaluate(RiskLevel risk){return switch(risk){case READ_ONLY->new Result(true,false,"Authorized ordinary project read");case WRITE,EXECUTION->new Result(false,true,"Explicit approval required");case DESTRUCTIVE,NETWORK->new Result(false,false,"Forbidden in MVP");};} }
