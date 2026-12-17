package com.astro.bot.model.entitys.register;

import com.astro.bot.model.entitys.primary.Contact;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "chats")
public class Chat {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Getter
    private Integer id;



    @Getter @Setter
    @CreationTimestamp(source = SourceType.DB)
    private LocalDateTime open_time;

    @Getter @Setter
    private LocalDateTime close_time;

    @Getter @Setter
    @ManyToOne(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Contact contact;

    @Getter @Setter
    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @NotNull
    private Contact client;

    @Getter @Setter
    private boolean active;

    @Getter @Setter
    @Column(length = 400)
    private String synthesis;

    //Messages handling constructors
    @OneToMany(
            mappedBy = "chat",
            cascade = CascadeType.PERSIST,
            orphanRemoval = true
    )
    @Getter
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
