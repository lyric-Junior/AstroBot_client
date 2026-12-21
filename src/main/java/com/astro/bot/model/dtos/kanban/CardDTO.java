package com.astro.bot.model.dtos.kanban;

import com.astro.bot.model.dtos.notify.NotifyDTO;
import com.astro.bot.model.entitys.kanban.primary.CardContent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CardDTO {

    @NotNull
    private Integer id;

    @Getter @Setter
    @Size(max = 30)
    @NotNull
    private String title;

    @Getter @Setter
    @Size(max = 60)
    private String subtitle;

    @Getter @Setter
    private Integer boardId;

    @Getter @Setter
    private CardContent cardContent;
}
