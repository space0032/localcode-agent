package dev.antariksh.localcode.workspace;
import java.nio.file.*; import java.security.*; import java.util.HexFormat; import org.springframework.stereotype.Service;
@Service public class FileSnapshotService { public byte[] read(Path p){try{return Files.readAllBytes(p);}catch(Exception e){throw new IllegalStateException(e);}} public String hash(byte[]b){try{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b));}catch(Exception e){throw new IllegalStateException(e);}} public String hash(Path p){return hash(read(p));} }
