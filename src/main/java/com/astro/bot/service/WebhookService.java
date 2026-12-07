package com.astro.bot.service;

import static com.astro.bot.settings.Settings.META_VERIFY_TOKEN;
import org.springframework.stereotype.Service;

@Service
public class WebhookService {

    //Environment variable
    private final String verify_token = META_VERIFY_TOKEN;

    public void processWebhook(String payload, String signature) {

    }
}
