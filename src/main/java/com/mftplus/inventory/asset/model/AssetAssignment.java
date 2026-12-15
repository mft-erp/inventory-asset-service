package com.mftplus.inventory.asset.model;

import com.mftplus.inventory.core.model.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.UUID;

/**
 * این کلاس اطلاعات تخصیص دارایی به کارکنان سازمان را نگهداری می‌کند.
 *
 * <p>شامل شناسه کارمند، شناسه دپارتمان، شناسه کاربر تخصیص‌دهنده،
 * تاریخ تخصیص، تاریخ بازگشت و توضیحات مربوط به تخصیص است.
 *
 * <p>هر تخصیص به یک دارایی از نوع {@link Asset} وابسته است.
 *
 * <p>شناسه‌های کارمند، دپارتمان و کاربر تخصیص‌دهنده
 * به‌صورت UUID ساده نگهداری می‌شوند و رابطه JPA ندارند.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از {@link BaseEntity}
 * به ارث می‌برد.
 *
 * @author Mohadese Saeedi
 * @see Asset
 * @since 1.0.0
 */
@Entity
@Table(name = "asset_assignments")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class AssetAssignment extends BaseEntity {

    /**
     * شناسه کارمندی که دارایی به او تخصیص داده شده است.
     */
    @Column(nullable = false)
    private UUID employeeId;

    /**
     * شناسه دپارتمان مربوط به تخصیص دارایی.
     */
    @Column(nullable = false)
    private UUID departmentId;

    /**
     * شناسه کاربری که تخصیص دارایی را انجام داده است.
     */
    @Column(nullable = false)
    private UUID assignedByUserId;

    /**
     * تاریخ تخصیص دارایی به کارمند.
     */
    @Column(nullable = false)
    private LocalDate assignedDate;

    /**
     * تاریخ بازگشت دارایی.
     *
     * <p>در صورتی که دارایی هنوز بازگردانده نشده باشد،
     * مقدار این فیلد null خواهد بود.
     */
    @Column
    private LocalDate returnedDate;

    /**
     * توضیحات مربوط به تخصیص دارایی، حداکثر 500 کاراکتر.
     */
    @Column(length = 500)
    private String description;

    /**
     * دارایی تخصیص داده شده.
     *
     * <p>مالک رابطه AssetAssignment است.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "asset_id", nullable = false)
    private Asset asset;
}