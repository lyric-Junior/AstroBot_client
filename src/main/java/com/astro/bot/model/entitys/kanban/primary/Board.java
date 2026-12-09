package com.astro.bot.model.entitys.kanban.primary;

import com.astro.bot.model.dtos.entitys.primary.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "boards")
public class Board {

    @Id@GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Getter
    private Integer id;

    @Getter @Setter
    private String title;

    @Getter @Setter
    private String subtitle;

    @Getter @Setter
    @OneToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY, mappedBy = "board"
    )
    private List<com.astro.bot.model.dtos.entitys.kanban.Card> cards;

    @Getter @Setter
    @ManyToOne(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    private User owner;
}
