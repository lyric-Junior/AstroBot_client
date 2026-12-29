package com.astro.bot.model.entitys.primary.register;

import com.astro.bot.model.entitys.primary.Client;
import com.astro.bot.model.entitys.primary.Contact;
import com.astro.bot.model.entitys.primary.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "chats")
public class Chat {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Getter
    private UUID id;

    @Getter @Setter
    @ManyToOne(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Contact contact;

    @Getter @Setter
    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @NotNull
    private Client client;

    @Getter @Setter
    private User owner;

    @Getter @Setter
    @Enumerated(EnumType.STRING)
    private ChatStatus status;

    @Getter @Setter
    @Column(length = 400)
    private String synthesis;

    @Getter @Setter
    @CreationTimestamp(source = SourceType.DB)
    private LocalDateTime open_time;

    @Getter @Setter
    private LocalDateTime close_time;

    //Messages handling constructors
    @Getter
    @OneToMany(
            mappedBy = "chat",
            cascade = {
                    CascadeType.PERSIST,
                    CascadeType.REMOVE
            },
            orphanRemoval = true
    )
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
}
