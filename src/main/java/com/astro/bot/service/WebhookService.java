package com.astro.bot.service;

import com.astro.bot.model.entitys.dto.meta.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.HexFormat;

@Service
public class WebhookService {

    @Value("${meta.service.app-secret}")
    private String appSecret;

    private final ObjectMapper objectMapper;

    public WebhookService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @SneakyThrows
    public boolean processWebhook(
            byte[] payload,
            String signature
    ) throws JsonProcessingException{

        if (!isValidSignature(payload, signature)) {
            return false;
        }

        MetaWebhookDTO webhook = objectMapper.readValue(
                payload,
                MetaWebhookDTO.class);

        if (webhook.entry() == null || webhook.entry().isEmpty()) {
            return true;
        }

        for (MetaEntryDTO entry : webhook.entry()) {
            if (entry.changes() == null) {
                continue;
            }

            for (MetaChangeDTO change : entry.changes()) {
                if (!"messages".equals(change.field())) {
                    continue;
                }
                MetaValueDTO value = change.value();

                for (MetaMessageDTO message : value.messages()) {
                    processMessage(message);
                }
            }
        }
        return true;
    }

    private boolean isValidSignature(
            byte[] payload,
            String signature
    ) {
        if (signature == null || signature.startsWith("sha256=")) {
            return false;
        }

        try {
            //Extract hash
            byte[] receivedHash = HexFormat.of()
                    .parseHex(
                            signature.substring(7)
                    );
            //Validate char length
            if (receivedHash.length != 32) {
                return false;
            }

            Mac mac = Mac.getInstance("HmacSHA256");

            SecretKeySpec secretKey = new SecretKeySpec(
                    appSecret.getBytes(StandardCharsets.UTF_8),
                    "HmacSHA256"
            );

            mac.init(secretKey);

            byte[] calculatedHash = mac.doFinal(payload);

            return MessageDigest.isEqual(
                    calculatedHash,
                    receivedHash
            );
        } catch (GeneralSecurityException | IllegalArgumentException e) {
            return false;
        }
    }

    private void processMessage(MetaMessageDTO messageDTO) {

    }
}