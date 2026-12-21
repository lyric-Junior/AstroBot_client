package com.astro.bot.model.entitys.kanban.elements;

import com.astro.bot.model.entitys.kanban.elements.sample.FileType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "documents")
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private UUID id;

    @NotNull
    @Getter @Setter
    @Size(min = 5, max = 40)
    private String name;

    @Getter @Setter
    private FileType type;

    @Getter @Setter
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "document")
    private List<Block> indexedBlocks;

    @Getter @Setter
    @NotNull
    private byte[] data;


}
