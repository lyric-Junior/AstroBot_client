package com.astro.bot.controller;

import com.astro.bot.service.WebhookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook/faceboook")
public class CallbackMeta {

    @Override
    private WebhookService service;

@GetMapping
private ResponseEntity<?> validarWebhookEndpoint(
        @RequestBody String payload,
        @RequestParam(
                value = "X-Hub-Signature-256",
                required = false
        ) String signature
) {
    return ;
}
}
