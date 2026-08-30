package dev.antariksh.localcode.workspace;
import java.io.IOException; import java.nio.file.*; import org.springframework.stereotype.Service;
@Service public class SecurePathResolver {
 private final SensitiveFilePolicy sensitive; public SecurePathResolver(SensitiveFilePolicy sensitive){this.sensitive=sensitive;}
 public Path canonicalRoot(Path root){ try { Path real=root.toRealPath(); if(!Files.isDirectory(real)) throw new SecurityException("Workspace must be a directory"); return real; } catch(IOException e){throw new IllegalArgumentException("Workspace does not exist",e);} }
 public Path resolve(Path root,String supplied,boolean allowMissing){
  if(supplied==null||supplied.isBlank()) supplied="."; if(supplied.indexOf('\0')>=0||supplied.contains("%2e")||supplied.contains("%2E")) throw new SecurityException("Encoded or invalid path rejected");
  String portable=supplied.replace('\\','/'); Path input=Path.of(portable); if(input.isAbsolute()||portable.matches("^[A-Za-z]:.*")||portable.startsWith("//")) throw new SecurityException("Absolute paths are forbidden");
  Path canonical=canonicalRoot(root), candidate=canonical.resolve(input).normalize(); if(!candidate.startsWith(canonical)) throw new SecurityException("Path escapes authorized workspace");
  Path relative=canonical.relativize(candidate); if(sensitive.isProtected(relative)) throw new SecurityException("Protected path rejected");
  try { Path existing=candidate; while(existing!=null&&!Files.exists(existing)) existing=existing.getParent(); if(existing==null||!existing.toRealPath().startsWith(canonical)) throw new SecurityException("Symbolic-link escape rejected"); if(Files.exists(candidate)&&!candidate.toRealPath().startsWith(canonical)) throw new SecurityException("Symbolic-link escape rejected"); }
  catch(IOException e){throw new SecurityException("Cannot safely resolve path",e);} if(!allowMissing&&!Files.exists(candidate)) throw new IllegalArgumentException("Path does not exist"); return candidate;
 }
}
