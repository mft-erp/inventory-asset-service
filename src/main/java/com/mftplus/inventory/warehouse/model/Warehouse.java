package com.mftplus.inventory.warehouse.model;

import com.mftplus.inventory.core.model.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;


import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "warehouses")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Warehouse extends BaseEntity {

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "address")
    private String address;

    @Column(name = "manager_employee_id")
    private UUID managerEmployeeId;

    @OneToMany(mappedBy = "warehouse", fetch = FetchType.LAZY)
    private List<InventoryBalance> inventoryBalances = new ArrayList<>();

    @OneToMany(mappedBy = "sourceWarehouse", fetch = FetchType.LAZY)
    private List<StockDocument> sourceDocuments = new ArrayList<>();

    @OneToMany(mappedBy = "destinationWarehouse", fetch = FetchType.LAZY)
    private List<StockDocument> destinationDocuments = new ArrayList<>();
}