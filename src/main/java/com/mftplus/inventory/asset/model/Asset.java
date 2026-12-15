package com.mftplus.inventory.asset.model;

import com.mftplus.inventory.asset.enums.AssetStatus;
import com.mftplus.inventory.core.model.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * این کلاس اطلاعات دارایی‌های سازمان را نگهداری می‌کند.
 *
 * <p>شامل شناسه اموال، نام، شماره سریال، تاریخ خرید،
 * هزینه خرید و وضعیت دارایی است.
 *
 * <p>هر دارایی به یک دسته‌بندی تعلق دارد و می‌تواند
 * با یک محصول و یک ردیف سند انبار مرتبط باشد.
 *
 * <p>همچنین هر دارایی می‌تواند دارای چندین سابقه تخصیص
 * از طریق {@link AssetAssignment} باشد.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از {@link BaseEntity}
 * به ارث می‌برد.
 *
 * @author Mohadese Saeedi
 * @see AssetCategory
 * @see AssetAssignment
 * @see AssetStatus
 * @see Product
 * @since 1.0.0
 */
@Entity
@Table(name = "assets")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Asset extends BaseEntity {

    /**
     * کد شناسایی اختصاصی دارایی.
     */
    @Column(nullable = false, length = 50)
    private String assetTag;

    /**
     * نام دارایی، حداکثر 100 کاراکتر.
     */
    @Column(nullable = false, length = 100)
    private String name;

    /**
     * شماره سریال دارایی، حداکثر 100 کاراکتر.
     */
    @Column(length = 100)
    private String serialNumber;

    /**
     * تاریخ خرید یا تحصیل دارایی.
     */
    @Column(nullable = false)
    private LocalDate acquisitionDate;

    /**
     * هزینه خرید دارایی.
     */
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal acquisitionCost;

    /**
     * وضعیت فعلی دارایی.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 25)
    private AssetStatus status;

    /**
     * دسته‌بندی دارایی.
     *
     * <p>هر دارایی دقیقاً به یک دسته‌بندی تعلق دارد.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "asset_category_id", nullable = false)
    private AssetCategory category;

    /**
     * محصول مرتبط با دارایی.
     *
     * <p>هر دارایی می‌تواند حداکثر به یک محصول مرتبط باشد.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    /**
     * ردیف سند انبار مبدأ دارایی.
     *
     * <p>هر دارایی می‌تواند حداکثر به یک ردیف سند انبار
     * به‌عنوان منبع ایجاد مرتبط باشد.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_stock_document_line_id")
    private StockDocumentLine source;

    /**
     * سوابق تخصیص این دارایی به کارکنان.
     *
     * <p>مالک رابطه AssetAssignment است.
     */
    @OneToMany(mappedBy = "asset")
    @Builder.Default
    private List<AssetAssignment> assignments = new ArrayList<>();
}
