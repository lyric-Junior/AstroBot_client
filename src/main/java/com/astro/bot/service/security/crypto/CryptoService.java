package com.astro.bot.service.security.crypto;

import com.google.crypto.tink.DeterministicAead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.TinkJsonProtoKeysetFormat;
import com.google.crypto.tink.daead.DeterministicAeadConfig2026;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Base64;

@Component
public class CryptoService {

    private final String prefix;
    private final DeterministicAead daead;

    private static final byte[] ASSOCIATED_DATA =
            "oryon:documentos:v2".getBytes(StandardCharsets.UTF_8);

    public CryptoService(
            @Value("${oryon.crypto.version}") String prefix,
            @Value("${oryon.crypto.service.crypto-keyset}") String keysetJson
    ) throws GeneralSecurityException {

        this.prefix = prefix;

        var configuration = DeterministicAeadConfig2026.get();

        KeysetHandle handle = TinkJsonProtoKeysetFormat.parseKeyset(
                keysetJson,
                configuration,
                InsecureSecretKeyAccess.get()
        );

        this.daead = handle.getPrimitive(
                configuration,
                DeterministicAead.class
        );
    }

    public String encrypt(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Value cannot be null or blank"
            );
        }

        try {
            byte[] encrypted = daead.encryptDeterministically(
                    value.getBytes(StandardCharsets.UTF_8),
                    ASSOCIATED_DATA
            );

            return prefix + Base64.getEncoder().encodeToString(encrypted);

        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Encryption failed", e);
        }
    }

    public String decrypt(String value) {
        if (value == null || !value.startsWith(prefix)) {
            throw new IllegalArgumentException("Invalid encrypted value");
        }

        try {
            byte[] encrypted = Base64.getDecoder()
                    .decode(value.substring(prefix.length()));

            byte[] decrypted = daead.decryptDeterministically(
                    encrypted,
                    ASSOCIATED_DATA
            );

            return new String(decrypted, StandardCharsets.UTF_8);

        } catch (GeneralSecurityException | IllegalArgumentException e) {
            throw new IllegalStateException("Decryption failed", e);
        }
    }
}