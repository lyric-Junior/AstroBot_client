package com.astro.bot.model.entitys.primary.register;

import com.astro.bot.model.entitys.primary.Contact;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "messages")
public class Message {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private UUID id;

    @Getter @Setter
    private Contact owner;

    @Getter @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    private Chat chat;

    @Getter @Setter
    @Enumerated(EnumType.STRING)
    private MessageStatus status;

    @Getter @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    @Size(min = 1, max = 4096)
    private String message;

    @Getter @Setter
    private LocalDateTime receivedAt;

    @Getter
    @CreationTimestamp(source = SourceType.VM)
    @Column(updatable = false, nullable = false)
    private Timestamp createdAt;

    @Getter
    @UpdateTimestamp(source = SourceType.DB)
    private Timestamp lastUpdate;

}
