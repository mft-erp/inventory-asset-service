package com.mftplus.inventory.warehouse.model;

import com.mftplus.inventory.core.model.BaseEntity;
import com.mftplus.inventory.warehouse.enums.StockDocumentStatus;
import com.mftplus.inventory.warehouse.enums.StockDocumentType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "stock_documents")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class StockDocument extends BaseEntity {

    @Column(name = "document_number", nullable = false)
    private String documentNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private StockDocumentType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private StockDocumentStatus status;

    @Column(name = "document_date", nullable = false)
    private LocalDate documentDate;

    @Column(name = "created_by_user_id")
    private UUID createdByUserId;

    @Column(name = "description")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_warehouse_id")
    private Warehouse sourceWarehouse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_warehouse_id")
    private Warehouse destinationWarehouse;

    @OneToMany(mappedBy = "stockDocument", fetch = FetchType.LAZY)
    private List<StockDocumentLine> lines = new ArrayList<>();
}
