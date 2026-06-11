package util;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.nio.charset.StandardCharsets;

public class AESUtil {

    // 🔐 EXACTLY 16 BYTES (AES-128)
    private static final String SECRET_KEY = "0123456789ABCDEF";

    private static final String ALGORITHM = "AES";

    // Encrypt
    public static String encrypt(String data) throws Exception {

        // 🔎 DEBUG – REMOVE LATER
        System.out.println("AES KEY LENGTH = " +
                SECRET_KEY.getBytes(StandardCharsets.UTF_8).length);

        SecretKeySpec key = new SecretKeySpec(
                SECRET_KEY.getBytes(StandardCharsets.UTF_8),
                ALGORITHM
        );

        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);

        byte[] encrypted = cipher.doFinal(
                data.getBytes(StandardCharsets.UTF_8)
        );

        return Base64.getEncoder().encodeToString(encrypted);
    }

    // Decrypt
    public static String decrypt(String encryptedData) throws Exception {

        SecretKeySpec key = new SecretKeySpec(
                SECRET_KEY.getBytes(StandardCharsets.UTF_8),
                ALGORITHM
        );

        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, key);

        byte[] decoded = Base64.getDecoder().decode(encryptedData);
        byte[] decrypted = cipher.doFinal(decoded);

        return new String(decrypted, StandardCharsets.UTF_8);
    }
}
