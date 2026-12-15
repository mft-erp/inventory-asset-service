package com.mftplus.inventory.warehouse.model;

import com.mftplus.inventory.core.model.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

/**
 * اطلاعات موجودی یک محصول در یک انبار مشخص را نگهداری می‌کند.
 *
 * <p>شامل مقدار موجودی فعلی و حداقل موجودی مجاز محصول در انبار است.
 *
 * <p>هر رکورد موجودی دقیقاً به یک محصول و یک انبار وابسته است.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از BaseEntity به ارث می‌برد.
 *
 * @author Mohadese Saeedi
 * @see Warehouse
 * @see Product
 * @since 1.0.0
 */
@Entity
@Table(name = "inventory_balances")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class InventoryBalance extends BaseEntity {

    /**
     * مقدار موجودی فعلی محصول در انبار.
     */
    @Column(nullable = false)
    private BigDecimal quantity;

    /**
     * حداقل موجودی مجاز محصول در انبار.
     */
    @Column(nullable = false)
    private BigDecimal minimumStock;

    /**
     * انباری که موجودی محصول در آن نگهداری می‌شود.
     *
     * <p>مالک رابطه با Warehouse است.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "warehouse_id", nullable = false)
    private Warehouse warehouse;

    /**
     * محصولی که این رکورد موجودی به آن اختصاص دارد.
     *
     * <p>مالک رابطه با Product است.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}