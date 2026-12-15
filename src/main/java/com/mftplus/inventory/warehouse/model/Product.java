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
 * اطلاعات محصولات قابل مدیریت در سیستم انبارداری را نگهداری می‌کند.
 *
 * <p>شامل شناسه کالا، نام، واحد اندازه‌گیری، وضعیت دارایی بودن
 * و وضعیت فعال بودن محصول است.
 *
 * <p>هر محصول به یک دسته‌بندی تعلق دارد و می‌تواند در چندین انبار
 * موجودی داشته باشد.
 *
 * <p>همچنین محصول می‌تواند در ردیف‌های مختلف اسناد انبار استفاده شود.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از BaseEntity به ارث می‌برد.
 *
 * @author Mohadese Saeedi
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
     * شناسه اختصاصی کالا (SKU).
     */
    @Column(nullable = false)
    private String sku;

    /**
     * نام محصول.
     */
    @Column(nullable = false)
    private String name;

    /**
     * واحد اندازه‌گیری محصول.
     */
    @Column(nullable = false)
    private String unit;

    /**
     * مشخص می‌کند که آیا محصول به‌عنوان دارایی قابل ردیابی است یا خیر.
     */
    @Column(nullable = false)
    private Boolean trackAsAsset;

    /**
     * وضعیت فعال بودن محصول.
     */
    @Column(nullable = false)
    private Boolean active;

    /**
     * دسته‌بندی مربوط به محصول.
     *
     * <p>مالک رابطه با ProductCategory است.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private ProductCategory category;

    /**
     * لیست موجودی‌های این محصول در انبارهای مختلف.
     *
     * <p>مالک رابطه InventoryBalance است.
     */
    @OneToMany(mappedBy = "product")
    private List<InventoryBalance> inventoryBalances;

    /**
     * لیست ردیف‌های اسناد انبار مربوط به این محصول.
     *
     * <p>مالک رابطه StockDocumentLine است.
     */
    @OneToMany(mappedBy = "product")
    private List<StockDocumentLine> stockDocumentLines;
}
