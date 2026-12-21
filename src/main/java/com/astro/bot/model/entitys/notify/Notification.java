package com.astro.bot.model.entitys.notify;

import com.astro.bot.model.dtos.notify.ReferenceDTO;
import com.astro.bot.model.entitys.primary.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import tools.jackson.databind.JsonNode;

import java.util.List;

@Entity
@Table(name = "notifications")
public class Notification {

    @Getter
    @Id @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;

    @Getter @Setter
    @Size(min = 10, max = 40)
    private String title;

    @Getter @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    private User owner;

    @Getter @Setter
    @Size(min = 15, max = 255)
    private String description;

    @Getter @Setter
    private List<ReferenceDTO> references;

    @Getter @Setter
    @Enumerated(value = EnumType.STRING)
    private NotifyType type;
}
