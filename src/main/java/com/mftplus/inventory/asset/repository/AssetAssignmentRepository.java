package com.mftplus.inventory.asset.repository;

import com.mftplus.inventory.asset.model.AssetAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت سوابق تخصیص دارایی‌ها ({@link AssetAssignment}).
 *
 * @author Mohadese Saeedi
 * @since 1.0.0
 */
@Repository
public interface AssetAssignmentRepository extends JpaRepository<AssetAssignment, UUID> {

    // region جست‌وجو بر اساس دارایی

    List<AssetAssignment> findAllByAssetId(UUID assetId);

    List<AssetAssignment> findAllByAssetIdOrderByAssignedDateDesc(UUID assetId);

    // endregion

    // region جست‌وجو بر اساس کارمند

    List<AssetAssignment> findAllByEmployeeId(UUID employeeId);

    List<AssetAssignment> findAllByEmployeeIdOrderByAssignedDateDesc(UUID employeeId);

    // endregion

    // region جست‌وجو بر اساس واحد سازمانی

    List<AssetAssignment> findAllByDepartmentId(UUID departmentId);

    // endregion

    // region جست‌وجو بر اساس تخصیص‌دهنده

    List<AssetAssignment> findAllByAssignedByUserId(UUID userId);

    // endregion

    // region جست‌وجو بر اساس تاریخ تخصیص

    List<AssetAssignment> findAllByAssignedDate(LocalDate assignedDate);

    List<AssetAssignment> findAllByAssignedDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );

    List<AssetAssignment> findAllByAssignedDateAfter(LocalDate date);

    List<AssetAssignment> findAllByAssignedDateBefore(LocalDate date);

    // endregion

    // region جست‌وجو بر اساس تاریخ بازگشت

    List<AssetAssignment> findAllByReturnedDateIsNull();

    List<AssetAssignment> findAllByReturnedDateIsNotNull();

    List<AssetAssignment> findAllByReturnedDate(LocalDate returnedDate);

    List<AssetAssignment> findAllByReturnedDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );

    // endregion

    // region بررسی تخصیص‌های فعال

    List<AssetAssignment> findAllByEmployeeIdAndReturnedDateIsNull(UUID employeeId);

    List<AssetAssignment> findAllByAssetIdAndReturnedDateIsNull(UUID assetId);

    boolean existsByAssetIdAndReturnedDateIsNull(UUID assetId);

    // endregion
}
