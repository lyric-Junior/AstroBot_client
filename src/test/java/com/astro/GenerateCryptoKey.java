package com.astro;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.TinkJsonProtoKeysetFormat;
import com.google.crypto.tink.daead.DeterministicAeadConfig;
import com.google.crypto.tink.daead.PredefinedDeterministicAeadParameters;

public class GenerateCryptoKey {

    public static void main(String[] args) throws Exception {
        DeterministicAeadConfig.register();

        KeysetHandle handle = KeysetHandle.generateNew(
                PredefinedDeterministicAeadParameters.AES256_SIV
        );

        String keyset = TinkJsonProtoKeysetFormat.serializeKeyset(
                handle,
                InsecureSecretKeyAccess.get()
        );

        System.out.println(keyset);
    }
}
