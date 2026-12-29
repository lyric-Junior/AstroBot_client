package com.astro.bot.service.security.crypto;

import org.springframework.context.annotation.Configuration;

@Configuration
public class CryptoSettings {

    private static CryptoService cryptoService;

    public CryptoSettings(CryptoService cryptoService) {
        CryptoSettings.cryptoService = cryptoService;
    }

    public static CryptoService getCryptoService() {
        if (cryptoService == null) {
            throw new IllegalStateException("cryptoService is not initialized!");
        }

        return cryptoService;
    }

}
