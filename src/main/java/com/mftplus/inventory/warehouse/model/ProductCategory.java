package com.mftplus.inventory.warehouse.model;

import com.mftplus.inventory.core.model.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;

/**
 * اطلاعات دسته‌بندی محصولات را نگهداری می‌کند.
 *
 * <p>هر دسته‌بندی دارای نام مشخصی است و می‌تواند به چندین محصول
 * اختصاص داده شود.
 *
 * <p>مالک رابطه با Product، کلاس Product است.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از BaseEntity به ارث می‌برد.
 *
 * @author Mohadese Saeedi
 * @since 1.0.0
 */
@Entity
@Table(name = "product_categories")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class ProductCategory extends BaseEntity {

    /**
     * نام دسته‌بندی محصول.
     */
    @Column(nullable = false)
    private String name;

    /**
     * لیست محصولاتی که در این دسته‌بندی قرار دارند.
     *
     * <p>مالک رابطه Product است.
     */
    @OneToMany(mappedBy = "category")
    private List<Product> products;
}
