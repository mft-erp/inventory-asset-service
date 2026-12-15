package com.mftplus.inventory.warehouse.repository;

import com.mftplus.inventory.warehouse.enums.StockDocumentStatus;
import com.mftplus.inventory.warehouse.enums.StockDocumentType;
import com.mftplus.inventory.warehouse.model.StockDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت اسناد انبار (StockDocument).
 *
 * <p>قواعد مشترک متدهای جست‌وجو:
 * <ul>
 *     <li>Between هر دو سر بازه را شامل می‌شود (بازه بسته).</li>
 *     <li>متدهای List در صورت نبود نتیجه، لیست خالی برمی‌گردانند.</li>
 *     <li>پارامترها باید غیر null باشند.</li>
 * </ul>
 *
 * @see StockDocument
 * @see StockDocumentType
 * @see StockDocumentStatus
 * @since 1.0.0
 */
@Repository
public interface StockDocumentRepository
        extends JpaRepository<StockDocument, UUID> {

    // region جست‌وجو بر اساس شماره سند

    Optional<StockDocument> findByDocumentNumber(String documentNumber);

    boolean existsByDocumentNumber(String documentNumber);

    // endregion

    // region جست‌وجو بر اساس نوع سند

    List<StockDocument> findAllByType(StockDocumentType type);

    // endregion

    // region جست‌وجو بر اساس وضعیت سند

    List<StockDocument> findAllByStatus(StockDocumentStatus status);

    // endregion

    // region جست‌وجو بر اساس نوع و وضعیت سند

    List<StockDocument> findAllByTypeAndStatus(
            StockDocumentType type,
            StockDocumentStatus status
    );

    // endregion

    // region جست‌وجو بر اساس تاریخ سند

    List<StockDocument> findAllByDocumentDate(LocalDate documentDate);

    List<StockDocument> findAllByDocumentDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );

    List<StockDocument> findAllByOrderByDocumentDateDesc();

    List<StockDocument> findAllByDocumentDateBetweenOrderByDocumentDateDesc(
            LocalDate startDate,
            LocalDate endDate
    );

    // endregion

    // region جست‌وجو بر اساس ایجادکننده سند

    List<StockDocument> findAllByCreatedByUserId(UUID userId);

    List<StockDocument> findAllByCreatedByUserIdAndStatus(
            UUID userId,
            StockDocumentStatus status
    );

    List<StockDocument> findAllByCreatedByUserIdAndType(
            UUID userId,
            StockDocumentType type
    );

    // endregion

    // region جست‌وجو بر اساس انبار مبدأ

    List<StockDocument> findAllBySourceWarehouse_Id(UUID warehouseId);

    List<StockDocument> findAllBySourceWarehouseIsNull();

    List<StockDocument> findAllBySourceWarehouseIsNotNull();

    // endregion

    // region جست‌وجو بر اساس انبار مقصد

    List<StockDocument> findAllByDestinationWarehouse_Id(UUID warehouseId);

    List<StockDocument> findAllByDestinationWarehouseIsNull();

    List<StockDocument> findAllByDestinationWarehouseIsNotNull();

    // endregion

    // region جست‌وجو بر اساس مبدأ و مقصد

    List<StockDocument> findAllBySourceWarehouse_IdAndDestinationWarehouse_Id(
            UUID sourceWarehouseId,
            UUID destinationWarehouseId
    );

    // endregion

    // region جست‌وجو بر اساس ردیف‌های سند

    List<StockDocument> findAllByLinesIsNotEmpty();

    List<StockDocument> findAllByLinesIsEmpty();

    // endregion

    // region جست‌وجو بر اساس ترکیب فیلترها

    List<StockDocument> findAllByStatusAndDocumentDateBetween(
            StockDocumentStatus status,
            LocalDate startDate,
            LocalDate endDate
    );

    List<StockDocument> findAllByTypeAndDocumentDateBetween(
            StockDocumentType type,
            LocalDate startDate,
            LocalDate endDate
    );

    List<StockDocument> findAllByTypeAndStatusAndDocumentDateBetween(
            StockDocumentType type,
            StockDocumentStatus status,
            LocalDate startDate,
            LocalDate endDate
    );

    // endregion
}