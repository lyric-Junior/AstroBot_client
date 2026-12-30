package com.astro.bot.service.primary.messages.notify;

import com.astro.bot.model.dtos.primary.notify.ReferenceDTO;
import com.astro.bot.respository.kanban.BlockRepo;
import com.astro.bot.respository.kanban.BoardRepo;
import com.astro.bot.respository.kanban.CardRepository;
import com.astro.bot.respository.kanban.DocumentRepo;
import com.astro.bot.respository.primary.register.ChatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ReferenceValidation {

    @Autowired
    private BoardRepo boardRepo;

    @Autowired
    private BlockRepo blockRepo;

    @Autowired
    private CardRepository cardRepo;

    @Autowired
    private DocumentRepo documentRepo;

    @Autowired
    private ChatRepo chatRepo;

    @Transactional(readOnly = true)
    public void areValid(List<ReferenceDTO> references) {

        for (ReferenceDTO reference : references) {
            boolean exists = switch (reference.getType()) {
                case BLOCK ->
                        blockRepo.existsById(UUID.fromString(reference.getReferenceId()));
                case BOARD ->
                        boardRepo.existsById(Integer.valueOf(reference.getReferenceId()));
                case CARD ->
                        cardRepo.existsById(Integer.valueOf(reference.getReferenceId()));
                case DOCUMENT ->
                        documentRepo.existsById(UUID.fromString(reference.getReferenceId()));
                case CHAT ->
                    chatRepo.existsById(UUID.fromString(reference.getReferenceId()));
            };
            //
            if (!exists) {
                throw new IllegalArgumentException(
                        "The indexed " + reference.getType() + " could not be found!"
                );
            }
        }
    }
}
