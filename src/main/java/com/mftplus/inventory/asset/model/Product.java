package com.mftplus.inventory.asset.model;

import com.mftplus.inventory.core.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

/**
 * این کلاس اطلاعات محصول مرتبط با دارایی‌های سازمان را نگهداری می‌کند.
 *
 * <p>هر محصول می‌تواند با چندین دارایی از نوع {@link Asset}
 * مرتبط باشد.
 *
 * <p>مالک رابطه با Asset کلاس Asset است.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از {@link BaseEntity}
 * به ارث می‌برد.
 *
 * @author Mohadese Saeedi
 * @see Asset
 * @since 1.0.0
 */
@Entity
@Table(name = "products")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Product extends BaseEntity {

    /**
     * دارایی‌های مرتبط با این محصول.
     *
     * <p>هر محصول می‌تواند به صفر یا چند دارایی مرتبط باشد.
     */
    @OneToMany(mappedBy = "product")
    @lombok.Builder.Default
    private List<Asset> assets = new ArrayList<>();
}