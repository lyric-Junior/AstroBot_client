package com.astro.bot.model.entitys.primary.notify;

import com.astro.bot.model.dtos.primary.notify.ReferenceDTO;
import com.astro.bot.model.entitys.primary.User;
import com.astro.bot.model.entitys.primary.sample.UserRole;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name = "notifications")
public class Notification {

    @Getter
    @Id @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;

    @Getter @Setter
    @Size(min = 10, max = 40)
    @NotNull @NotEmpty
    private String title;

    @Getter @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    private User owner;

    @Getter @Setter
    @Enumerated(EnumType.STRING)
    private UserRole group;

    @Getter @Setter
    @NotNull @NotEmpty
    private Timestamp timestamp;

    @Getter @Setter
    @Size(min = 15, max = 255)
    @NotNull @NotEmpty
    private String description;

    @Getter @Setter
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "JSON")
    private List<ReferenceDTO> references;

    @Getter @Setter
    @Enumerated(value = EnumType.STRING)
    private NotifyType type;

    @Getter @Setter
    @OneToMany(mappedBy = "notification")
    private List<NotificationRead> reads;
}
