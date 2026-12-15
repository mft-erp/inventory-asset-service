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
 * اطلاعات ردیف‌های اسناد انبار را نگهداری می‌کند.
 *
 * <p>شامل مقدار محصول، قیمت واحد و توضیحات مربوط به ردیف سند است.
 *
 * <p>هر ردیف دقیقاً به یک سند انبار و یک محصول وابسته است.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از BaseEntity به ارث می‌برد.
 *
 * @author
 * @see StockDocument
 * @see Product
 * @since 1.0.0
 */
@Entity
@Table(name = "stock_document_lines")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class StockDocumentLine extends BaseEntity {

    /**
     * تعداد یا مقدار محصول در این ردیف سند.
     */
    @Column(nullable = false)
    private BigDecimal quantity;

    /**
     * قیمت واحد محصول در زمان ثبت سند.
     */
    @Column(nullable = false)
    private BigDecimal unitCost;

    /**
     * توضیحات مربوط به ردیف سند.
     */
    @Column
    private String description;

    /**
     * سند انباری که این ردیف به آن تعلق دارد.
     *
     * <p>مالک رابطه با StockDocument است.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "stock_document_id", nullable = false)
    private StockDocument stockDocument;

    /**
     * محصول مربوط به این ردیف سند.
     *
     * <p>مالک رابطه با Product است.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}