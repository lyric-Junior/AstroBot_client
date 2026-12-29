package com.astro.bot.model.dtos.llm;

import com.astro.bot.model.dtos.primary.ClientDTO;
import com.astro.bot.model.dtos.primary.ContactDTO;
import com.astro.bot.model.dtos.primary.UserDTO;
import com.astro.bot.model.dtos.primary.register.ChatDTO;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class GeneralContextDTO {

    @NotNull
    private ChatDTO chat;

    @NotNull
    private String userWaId;

    @NotNull
    private ContactDTO indexContact;

    private ClientDTO indexClient;

    private UserDTO indexUser;

}
