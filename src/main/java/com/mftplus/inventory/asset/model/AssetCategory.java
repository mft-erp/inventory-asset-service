package com.mftplus.inventory.asset.model;

import com.mftplus.inventory.core.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * این کلاس اطلاعات دسته‌بندی دارایی‌های سازمان را نگهداری می‌کند.
 *
 * <p>هر دسته‌بندی دارای نام مشخصی است و می‌تواند به چندین دارایی
 * از نوع {@link Asset} اختصاص داده شود.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از {@link BaseEntity} به ارث می‌برد.
 *
 * @author Mohadese Saeedi
 * @see Asset
 * @since 1.0.0
 */
@Entity
@Table(name = "asset_categories")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class AssetCategory extends BaseEntity {

    /**
     * نام دسته‌بندی دارایی، حداکثر 100 کاراکتر.
     */
    @Column(nullable = false, length = 100)
    private String name;
}