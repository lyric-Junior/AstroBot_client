package com.astro.bot.model.entitys.kanban;

import com.astro.bot.model.entitys.Contact;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "chats")
public class Chat {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Getter
    private Integer id;

    @Getter @Setter
    private LocalDate date;

    @Getter @Setter
    private LocalTime open_time;

    @Getter @Setter
    private LocalTime close_time;

    @Getter @Setter
    private boolean open;

    @Getter @Setter
    @ManyToOne(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    private Contact contact;

    @Getter @Setter
    private String synthesis;
}
