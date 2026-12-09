package com.astro.bot.model.entitys.register;

import com.astro.bot.model.entitys.primary.Client;
import com.astro.bot.model.entitys.primary.Contact;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "chats")
public class Chat {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Getter
    private Integer id;

    @Getter @Setter
    private LocalDate date;

    @Getter
    @OneToMany(
            mappedBy = "chat",
            cascade = CascadeType.PERSIST,
            orphanRemoval = true
    )
    @JoinColumn(nullable = false)
    private List<Message> messages;

    //Message flow handling
    public void addMessage(Message message) {
        messages.add(message);
        message.setChat(this);
    }

    public void removeMessage(Message message) {
        messages.remove(message);
        message.setChat(this);
    }

    @Getter @Setter
    private LocalTime open_time;

    @Getter @Setter
    private LocalTime close_time;

    @Getter @Setter
    private boolean open;

    @Getter @Setter
    @ManyToOne(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Contact contact;

    @Getter @Setter
    private Client client;

    @Getter @Setter
    private String synthesis;
}
