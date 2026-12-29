package com.astro.bot.model.entitys.primary;

import com.astro.bot.model.entitys.primary.register.Chat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "contacts")
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private UUID id;

    @Getter @Setter
    @OneToOne(mappedBy = "contact")
    @NotNull
    private Client client;

    @Getter @Setter
    @NotNull
    @Column(nullable = false, length = 20)
    @Pattern(
            regexp = "^\\+[1-9]\\d{1,14}$",
            message = "Número de telefone inválido. Utilize o padrão internacional."
    )
    private String number;

    @Getter @Setter
    @OneToMany(mappedBy = "contato")
    private List<Chat> indexedChats;

}
