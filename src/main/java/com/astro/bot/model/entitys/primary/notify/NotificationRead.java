package com.astro.bot.model.entitys.primary.notify;

import com.astro.bot.model.entitys.primary.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;

import java.sql.Timestamp;

@Entity
@Table(
        //Unique constraints, same user cant read twice
        name = "notification_reads",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {
                        "notification_id", "user_id"
                })
        }
)
public class NotificationRead {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Getter
    private Integer id;

    @Getter @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    private Notification notification;

    @Getter @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    @Getter
    @CreationTimestamp(source = SourceType.DB)
    @Column(name = "created_at")
    private Timestamp createdAt;
}
