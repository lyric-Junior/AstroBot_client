package com.astro.bot.model.entitys.kanban.primary;

import com.astro.bot.model.entitys.primary.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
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
    @NotNull
    private String title;

    @Getter @Setter
    private String subtitle;

    @Getter
    @OneToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY, mappedBy = "board",
            orphanRemoval = true
    )
    private List<Card> cards;

    public void addCard(Card card) {
        cards.add(card);
        card.setBoard(this);
    }

    public void removeCard(Card card) {
        cards.remove(card);
        card.setBoard(null);
    }

    @Getter @Setter
    @ManyToOne(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    private User owner;
}
