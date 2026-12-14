package com.astro.bot.model.entitys.kanban.primary;

import com.astro.bot.model.entitys.kanban.elements.BlockDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "card_contents")
public class CardContent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private UUID id;

    @OneToOne(mappedBy = "content")
    @Getter @Setter
    private Card card;

    @Getter @Setter
    @OneToMany(
            cascade = CascadeType.PERSIST,
            orphanRemoval = true,
            mappedBy = "cardContent"
    )
    private List<BlockDTO> blocks;
}
