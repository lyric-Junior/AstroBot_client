package com.astro.bot.model.entitys.kanban;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "cards")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Integer id;
}
