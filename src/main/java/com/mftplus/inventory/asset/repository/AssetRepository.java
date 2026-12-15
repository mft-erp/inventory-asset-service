package com.mftplus.inventory.asset.repository;

import com.mftplus.inventory.asset.enums.AssetStatus;
import com.mftplus.inventory.asset.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت اطلاعات دارایی‌ها ({@link Asset}).
 *
 * <p>قواعد مشترک متدهای جست‌وجو:
 * <ul>
 *     <li>{@code Between} هر دو سر بازه را شامل می‌شود.</li>
 *     <li>{@code Before} و {@code After} مقایسه اکید هستند.</li>
 *     <li>متدهای دارای خروجی {@link List} در صورت نبود نتیجه، لیست خالی برمی‌گردانند.</li>
 * </ul>
 *
 * @author Mohadese Saeedi
 * @see AssetStatus
 * @since 1.0.0
 */
@Repository
public interface AssetRepository extends JpaRepository<Asset, UUID> {

    // region جست‌وجو بر اساس شناسه و نام دارایی

    Optional<Asset> findByAssetTag(String assetTag);

    boolean existsByAssetTag(String assetTag);

    List<Asset> findAllByName(String name);

    List<Asset> findAllByNameContaining(String name);

    List<Asset> findAllByNameContainingIgnoreCase(String name);

    // endregion

    // region جست‌وجو بر اساس شماره سریال

    Optional<Asset> findBySerialNumber(String serialNumber);

    boolean existsBySerialNumber(String serialNumber);

    List<Asset> findAllBySerialNumberContaining(String serialNumber);

    // endregion

    // region جست‌وجو بر اساس وضعیت دارایی

    List<Asset> findAllByStatus(AssetStatus status);

    boolean existsByAssetTagAndStatus(String assetTag, AssetStatus status);

    // endregion

    // region جست‌وجو بر اساس دسته‌بندی

    List<Asset> findAllByCategoryId(UUID categoryId);

    List<Asset> findAllByCategoryName(String categoryName);

    // endregion

    // region جست‌وجو بر اساس محصول

    List<Asset> findAllByProductId(UUID productId);

    List<Asset> findAllByProductIsNull();

    List<Asset> findAllByProductIsNotNull();

    // endregion

    // region جست‌وجو بر اساس سند ورودی انبار

    List<Asset> findAllBySourceId(UUID sourceId);

    List<Asset> findAllBySourceIsNull();

    List<Asset> findAllBySourceIsNotNull();

    // endregion

    // region جست‌وجو بر اساس تاریخ تحصیل دارایی

    List<Asset> findAllByAcquisitionDate(LocalDate acquisitionDate);

    List<Asset> findAllByAcquisitionDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );

    List<Asset> findAllByAcquisitionDateBefore(LocalDate date);

    List<Asset> findAllByAcquisitionDateAfter(LocalDate date);

    List<Asset> findAllByOrderByAcquisitionDateDesc();

    // endregion

    // region جست‌وجو بر اساس هزینه تحصیل

    List<Asset> findAllByAcquisitionCost(BigDecimal acquisitionCost);

    List<Asset> findAllByAcquisitionCostGreaterThan(BigDecimal amount);

    List<Asset> findAllByAcquisitionCostLessThan(BigDecimal amount);

    List<Asset> findAllByAcquisitionCostBetween(
            BigDecimal minCost,
            BigDecimal maxCost
    );

    // endregion

    // region جست‌وجو بر اساس تخصیص دارایی

    List<Asset> findAllByAssignmentsIsNotEmpty();

    List<Asset> findAllByAssignmentsIsEmpty();

    // endregion
}
