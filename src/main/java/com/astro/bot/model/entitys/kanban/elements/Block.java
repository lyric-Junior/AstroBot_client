package com.astro.bot.model.entitys.kanban.elements;

import com.astro.bot.model.entitys.kanban.primary.CardContent;
import com.astro.bot.model.entitys.primary.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import tools.jackson.databind.JsonNode;

import java.util.UUID;

@Entity
@Table(name = "blocks")
public class Block {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private UUID id;

    @Getter @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "card_id")
    private CardContent cardContent;

    @ManyToOne(fetch = FetchType.LAZY)
    @Getter @Setter
    private User owner;

    @Getter @Setter
    @ManyToOne(
            fetch = FetchType.LAZY
    )
    private Document document;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "JSON")
    @Getter @Setter
    private JsonNode data;


}
