package com.astro.bot.model.entitys.kanban.elements;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.sql.Blob;
import java.util.UUID;

@Entity
@Table(name = "documents")
public class Document {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private UUID id;

    @Getter @Setter
    @Size(min = 5, max = 60)
    private String name;

    @Getter @Setter
    private Blob file;
}
