package com.mftplus.inventory.asset.model;

import com.mftplus.inventory.asset.enums.AssetStatus;
import com.mftplus.inventory.core.model.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="assets")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Asset extends BaseEntity {

    @Column(name="asset_tag")
    private String assetTag;

    @Column(name="name")
    private String name;

    @Column(name="serial_number")
    private String serialNumber;


    @Column(name="acquisition_date")
    private LocalDate acquisitionDate;

    @Column(name="acquisition_cost")
    private BigDecimal acquisitionCost;

    @Enumerated(EnumType.STRING)
    @Column(name="asset_status")
    private AssetStatus status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private AssetCategory category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_id")
    private StockDocumentLine source;

    @OneToMany(mappedBy = "asset")
    private List<AssetAssignment> assignments = new ArrayList<>();

}
