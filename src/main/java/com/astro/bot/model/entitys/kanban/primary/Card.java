package com.astro.bot.model.entitys.kanban.primary;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cards")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Integer id;

    @Getter @Setter
    @Column(name = "title", nullable = false)
    @Size(max = 30)
    private String title;

    @Getter @Setter
    @Column(name = "subtitle")
    @Size(max = 60)
    private String subtitle;

    @Getter @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    private Board board;
}
