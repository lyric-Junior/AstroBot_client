package com.astro.bot.model.entitys.kanban.primary;

import com.astro.bot.model.entitys.primary.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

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
    @NotNull
    private String title;

    @Getter @Setter
    @Column(name = "subtitle")
    @Size(max = 60)
    private String subtitle;

    @Getter @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    @NotNull
    private Board board;

    @Getter @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    private User owner;

    @Getter @Setter
    @OneToOne(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY
    )
    private CardContent content;
}
