package dev.antariksh.localcode.workspace;
import java.nio.file.Path; import java.util.*; import java.util.regex.Pattern; import org.springframework.stereotype.Service;
@Service public class SensitiveFilePolicy {
 private static final List<Pattern> FILES=List.of("^\\.env(?:\\..*)?$",".*\\.(?:pem|key|p12|pfx)$","^credentials\\.json$","^secrets\\..*$","^application-(?:prod|production)\\.(?:properties|yml|yaml)$").stream().map(s->Pattern.compile(s,Pattern.CASE_INSENSITIVE)).toList();
 private static final Set<String> DIRS=Set.of(".ssh",".aws",".azure",".gnupg","target","build","node_modules",".idea",".vscode");
 public boolean isProtected(Path relative){ for(Path p:relative) if(DIRS.contains(p.toString().toLowerCase(Locale.ROOT))) return true; String f=relative.getFileName()==null?"":relative.getFileName().toString(); if(FILES.stream().anyMatch(p->p.matcher(f).matches())) return true; String s=relative.toString().replace('\\','/').toLowerCase(Locale.ROOT); return s.startsWith(".git/objects/")||s.equals(".git/objects"); }
}
