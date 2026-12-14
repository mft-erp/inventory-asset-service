package com.mftplus.inventory.asset.model;

import com.mftplus.inventory.core.model.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="stock_document_lines")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class StockDocumentLine extends BaseEntity {

    @OneToMany(mappedBy = "source")
    private List<Asset> assets = new ArrayList<>();
}