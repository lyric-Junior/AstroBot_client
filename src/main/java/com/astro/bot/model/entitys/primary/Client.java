package com.astro.bot.model.entitys.primary;

import com.astro.bot.model.entitys.primary.sample.ClientCt;
import com.astro.bot.service.security.crypto.CryptoConverter;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "clientes")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Getter
    private Integer id;

    @Getter @Setter
    @Column(nullable = false)
    private ClientCt category;

    @Getter @Setter
    @Column(nullable = false, length = 50)
    private String name;

    @Getter @Setter
    @OneToOne(
            fetch = FetchType.EAGER,
            cascade = CascadeType.PERSIST
    )
    private Contact contact;

    @Getter @Setter
    @Column(length = 255)
    @Convert(converter = CryptoConverter.class)
    @Pattern(
            regexp = "^\\d{11}$",
            message = "CPF deve conter exatamente 11 dígitos"
    )
    private String cpf;

    @Getter @Setter
    @NotNull @NotBlank
    private LocalDateTime birthday;

    @Getter @Setter
    @Column(nullable = false, length = 255)
    @Convert(converter = CryptoConverter.class)
    @Pattern(
            regexp = "^\\d{14}$",
            message = "CNPJ deve conter exatamente 14 dígitos"
    )
    private String cnpj;

    @Getter @Setter
    @Column(length = 50, nullable = false)
    private String email;

    @Getter
    @CreationTimestamp(source = SourceType.DB)
    private Timestamp created_at;

    @Getter
    @UpdateTimestamp(source = SourceType.DB)
    private Timestamp updated_at;

}
