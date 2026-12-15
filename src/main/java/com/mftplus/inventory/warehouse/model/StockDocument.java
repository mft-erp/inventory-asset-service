package com.mftplus.inventory.warehouse.model;

import com.mftplus.inventory.core.model.BaseEntity;
import com.mftplus.inventory.warehouse.enums.StockDocumentStatus;
import com.mftplus.inventory.warehouse.enums.StockDocumentType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * اطلاعات اسناد انبار را نگهداری می‌کند.
 *
 * <p>شامل شماره سند، نوع سند، وضعیت سند، تاریخ ثبت، شناسه کاربر
 * ایجادکننده و توضیحات است.
 *
 * <p>هر سند می‌تواند دارای یک انبار مبدأ و یک انبار مقصد باشد
 * و شامل چندین ردیف سند انبار است.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از BaseEntity به ارث می‌برد.
 *
 * @author Mohadese Saeedi
 * @see StockDocumentType
 * @see StockDocumentStatus
 * @see StockDocumentLine
 * @since 1.0.0
 */
@Entity
@Table(name = "stock_documents")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class StockDocument extends BaseEntity {

    /**
     * شماره اختصاصی سند انبار.
     */
    @Column(nullable = false)
    private String documentNumber;

    /**
     * نوع سند انبار.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private StockDocumentType type;

    /**
     * وضعیت فعلی سند انبار.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private StockDocumentStatus status;

    /**
     * تاریخ ثبت سند انبار.
     */
    @Column(nullable = false)
    private LocalDate documentDate;

    /**
     * شناسه کاربری که سند را ایجاد کرده است
     * (شناسه ساده است، نه رابطه JPA).
     */
    @Column(name = "created_by_user_id", nullable = false)
    private UUID createdByUserId;

    /**
     * توضیحات مربوط به سند انبار.
     */
    @Column
    private String description;

    /**
     * انبار مبدأ سند انبار.
     *
     * <p>این فیلد اختیاری است و مالک رابطه با Warehouse است.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_warehouse_id")
    private Warehouse sourceWarehouse;

    /**
     * انبار مقصد سند انبار.
     *
     * <p>این فیلد اختیاری است و مالک رابطه با Warehouse است.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_warehouse_id")
    private Warehouse destinationWarehouse;

    /**
     * لیست ردیف‌های مربوط به سند انبار.
     *
     * <p>مالک رابطه StockDocumentLine است.
     */
    @OneToMany(mappedBy = "stockDocument")
    private List<StockDocumentLine> lines;
}