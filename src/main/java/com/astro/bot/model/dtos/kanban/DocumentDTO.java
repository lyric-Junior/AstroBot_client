package com.astro.bot.model.dtos.kanban;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.sql.Blob;
import java.util.UUID;

@Getter @Setter
public class DocumentDTO {

    @NotNull
    private UUID id;

    @NotNull
    private String name;

    @NotNull
    private Blob data;

    @NotNull
    private Integer userId;

}
