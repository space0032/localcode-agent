package dev.antariksh.localcode.workspace;

import dev.antariksh.localcode.config.LocalCodeProperties;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.nio.file.attribute.PosixFilePermission;
import java.security.SecureRandom;
import java.util.*;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.stereotype.Service;

/** Encrypts rollback snapshots before they enter SQLite. The local key is never logged or sent to a model. */
@Service
public class SnapshotCipher {
 private static final int NONCE_BYTES=12;
 private final SecretKeySpec key;
 public SnapshotCipher(LocalCodeProperties properties){this.key=new SecretKeySpec(loadOrCreate(Path.of(properties.snapshotKeyFile())),"AES");}
 public byte[] encrypt(byte[] plain){try{byte[]nonce=new byte[NONCE_BYTES];new SecureRandom().nextBytes(nonce);Cipher cipher=Cipher.getInstance("AES/GCM/NoPadding");cipher.init(Cipher.ENCRYPT_MODE,key,new GCMParameterSpec(128,nonce));byte[]encrypted=cipher.doFinal(plain);byte[]result=Arrays.copyOf(nonce,nonce.length+encrypted.length);System.arraycopy(encrypted,0,result,nonce.length,encrypted.length);return result;}catch(Exception e){throw new IllegalStateException("Could not protect task snapshot",e);}}
 public byte[] decrypt(byte[] encrypted){try{if(encrypted==null||encrypted.length<=NONCE_BYTES)throw new IllegalArgumentException("Invalid encrypted snapshot");Cipher cipher=Cipher.getInstance("AES/GCM/NoPadding");cipher.init(Cipher.DECRYPT_MODE,key,new GCMParameterSpec(128,encrypted,0,NONCE_BYTES));return cipher.doFinal(encrypted,NONCE_BYTES,encrypted.length-NONCE_BYTES);}catch(Exception e){throw new IllegalStateException("Could not decrypt task snapshot",e);}}
 private static synchronized byte[]loadOrCreate(Path path){try{Path absolute=path.toAbsolutePath().normalize();if(Files.exists(absolute)){byte[]decoded=Base64.getDecoder().decode(Files.readString(absolute,StandardCharsets.US_ASCII).trim());if(decoded.length!=32)throw new IllegalStateException("Snapshot key must contain 32 bytes");return decoded;}Path parent=absolute.getParent();if(parent!=null)Files.createDirectories(parent);byte[]created=new byte[32];new SecureRandom().nextBytes(created);Files.writeString(absolute,Base64.getEncoder().encodeToString(created),StandardCharsets.US_ASCII,StandardOpenOption.CREATE_NEW,StandardOpenOption.WRITE);protect(absolute);return created;}catch(Exception e){throw new IllegalStateException("Could not load or create the local snapshot key",e);}}
 private static void protect(Path path){try{Files.setPosixFilePermissions(path,EnumSet.of(PosixFilePermission.OWNER_READ,PosixFilePermission.OWNER_WRITE));}catch(UnsupportedOperationException|java.io.IOException ignored){try{Files.setAttribute(path,"dos:hidden",true);}catch(Exception ignoredToo){/* Best effort; same-user local compromise remains out of scope. */}}}
}
