package com.astro;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.TinkJsonProtoKeysetFormat;
import com.google.crypto.tink.daead.DeterministicAeadConfig2026;
import com.google.crypto.tink.daead.PredefinedDeterministicAeadParameters;

import java.security.GeneralSecurityException;

public class GenerateCryptoKey {

    public static void main(String[] args) throws GeneralSecurityException {

        var configuration = DeterministicAeadConfig2026.get();

        KeysetHandle handle = KeysetHandle.generateNew(
                PredefinedDeterministicAeadParameters.AES256_SIV,
                configuration
        );

        String keyset = TinkJsonProtoKeysetFormat.serializeKeyset(
                handle,
                configuration,
                InsecureSecretKeyAccess.get()
        );

        System.out.println(keyset);
    }
}