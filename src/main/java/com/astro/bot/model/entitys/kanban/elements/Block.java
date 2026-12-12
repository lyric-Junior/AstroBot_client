package com.astro.bot.model.entitys.kanban.elements;

import com.astro.bot.model.entitys.kanban.sample.BlockType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;

import java.util.UUID;

@Entity
@Table(name = "blocks")
public class Block {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @Getter @Setter
    private BlockType type;

    @ManyToOne(fetch = FetchType.LAZY)
    @Getter @Setter
    private TColumn tColumn;

    @Getter @Setter
    private JacksonProperties.Json data;

}
