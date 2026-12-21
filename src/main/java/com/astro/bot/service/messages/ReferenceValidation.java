package com.astro.bot.service.messages;

import com.astro.bot.model.dtos.notify.ReferenceDTO;
import com.astro.bot.model.dtos.notify.ReferenceType;
import com.astro.bot.respository.kanban.BlockRepo;
import com.astro.bot.respository.kanban.BoardRepo;
import com.astro.bot.respository.kanban.CardRepository;
import com.astro.bot.respository.kanban.DocumentRepo;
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

    @Transactional(readOnly = true)
    public boolean areValid(List<ReferenceDTO> references) {
        //Verify references
        references.forEach(referenceDTO -> {

            //EachType
            if (referenceDTO.getType() == ReferenceType.BLOCK) {
                boolean exists = blockRepo.existsById(UUID.fromString(referenceDTO.getReferenceId()));
                if (!exists) {
                    throw new IllegalArgumentException("The indexed Block could not be found!");
                }
            }
            if (referenceDTO.getType() == ReferenceType.BOARD) {
                boolean exists = boardRepo.existsById(Integer.valueOf(referenceDTO.getReferenceId()));
                if (!exists) {
                    throw new IllegalArgumentException("The indexed Board could not be found!");
                }
            }
            if (referenceDTO.getType() == ReferenceType.CARD) {
                boolean exists = cardRepo.existsById(Integer.valueOf(referenceDTO.getReferenceId()));
                if (!exists) {
                    throw new IllegalArgumentException("The indexed Card could not be found!");
                }
            }
            if (referenceDTO.getType() == ReferenceType.DOCUMENT) {
                boolean exists = documentRepo.existsById(UUID.fromString(referenceDTO.getReferenceId()));
                if (!exists) {
                    throw new IllegalArgumentException("The indexed Document could not be found!");
                }
            }
        });

        return true;
    }
}
