package com.astro.bot.service.crypto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

@Component
public class CryptoService {

    //Encryption variables
    private static final int NONCE_LENGTH = 12;
    private static final int TAG_LENGTH = 128;

    @Value("${astro.crypto.service.encryption-algorithm}")
    private String ENCRYPTION_ALGORITHM;

    @Autowired
    private SecretKeySpec secretKey;
    @Autowired
    private SecureRandom secureRandom;

    public CryptoService(
            @Value("${app.crypto.encryption-key}") String key
    ) {
        byte[] decoded = Base64.getDecoder().decode(key);

        if (decoded.length != 32) {
            throw new IllegalArgumentException("Invalid key length");
        }

        this.secretKey = new SecretKeySpec(decoded, "AES");
    }

    //Encryption method
    public String encrypt(String value) {
        //No null values here
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Value cannot be null or blank");
        }
        try {
            byte[] nonce = new byte[NONCE_LENGTH];
            //Generate random set of bytes
            secureRandom.nextBytes(nonce);

            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

            cipher.init(
                    Cipher.ENCRYPT_MODE,
                    secretKey,
                    new GCMParameterSpec(TAG_LENGTH, nonce)
            );

            byte[] encrypted = cipher.doFinal(
                    value.getBytes(StandardCharsets.UTF_8)
            );

            ByteBuffer buffer = ByteBuffer.allocate(nonce.length + encrypted.length);
            buffer.put(nonce).put(encrypted);

            return "v1:" + Base64.getEncoder().encodeToString(buffer.array());
        } catch (Exception e) {
            throw new IllegalStateException("Encryption failed!", e);
        }
    }

    public String decrypt(String value) {
        //Verify for empty ou blank Strings
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Value cannot be null or blank");
        }
        try {
            //Verify for valid prefix
            if (!value.startsWith("v1:")) {
                throw new IllegalArgumentException("Invalid value");
            }

            byte[] decoded = Base64
                    .getDecoder()
                    .decode(
                            value.substring(3)
                    );
            
            ByteBuffer buffer = ByteBuffer.wrap(decoded);

            byte[] nonce = new byte[NONCE_LENGTH];
            buffer.get(nonce);

            byte[] encrypted = new byte[buffer.remaining()];
            buffer.get(encrypted);

            Cipher cipher = Cipher
                    .getInstance(ENCRYPTION_ALGORITHM);

            cipher.init(
                    Cipher.DECRYPT_MODE,
                    secretKey,
                    new GCMParameterSpec(TAG_LENGTH, nonce)
            );

            byte[] decrypted = cipher.doFinal(encrypted);

            return new String(decrypted, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new
                    IllegalStateException(
                            "Decryption failed!", e
            );
        }
    }
}
