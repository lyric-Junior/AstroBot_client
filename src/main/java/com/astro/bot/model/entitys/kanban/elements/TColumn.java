package com.astro.bot.model.entitys.kanban.elements;

import com.astro.bot.model.entitys.kanban.sample.ColumnType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "columns")
public class TColumn {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private UUID id;

    @Getter @Setter
    @Column(nullable = false)
    private ColumnType type;

    @OneToOne
    @Getter @Setter
    private Document document;

    @OneToMany(
            mappedBy = "tColumn",
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<Block> blocks;

    public void addBlock(Block obj) {
        blocks.add(obj);
        obj.setTColumn(this);
    }

    public void removeBlock(Block obj) {
        blocks.remove(obj);
        obj.setTColumn(null);
    }

    @Getter
    @CreationTimestamp(source = SourceType.DB)
    private Timestamp creationDate;

    @Getter
    @UpdateTimestamp(source = SourceType.DB)
    private Timestamp updateDate;
}
