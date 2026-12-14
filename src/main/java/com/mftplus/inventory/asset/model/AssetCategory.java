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
@Table(name="asset_categories")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class AssetCategory extends BaseEntity {

    @Column(name="name")
    private String name;

    @OneToMany(mappedBy = "category")
    private List<Asset> assets = new ArrayList<>();

}