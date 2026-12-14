package com.mftplus.inventory.asset.model;

import com.mftplus.inventory.core.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name="asset_assignments")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class AssetAssignment extends BaseEntity {

    @Column(name="employee_id")
    private UUID employeeId;

    @Column(name="department_id")
    private UUID departmentId;

    @Column(name="assigned_by_user_id")
    private UUID assignedByUserId;

    @Column(name="assigned_date")
    private LocalDate assignedDate;

    @Column(name="returned_date")
    private LocalDate returnedDate;

    @Column(name="description")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "asset_id", nullable = false)
    private Asset asset;

}