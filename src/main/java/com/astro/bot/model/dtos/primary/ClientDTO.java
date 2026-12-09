package com.astro.bot.model.dtos.primary;

import com.astro.bot.model.entitys.primary.sample.ClientCt;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ClientDTO {

    private int id;

    private ClientCt category;

    private String name;

    private String email;
}
