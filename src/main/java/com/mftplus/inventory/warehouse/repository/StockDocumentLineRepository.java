package com.mftplus.inventory.warehouse.repository;


import com.mftplus.inventory.warehouse.model.StockDocumentLine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت ردیف‌های اسناد انبار
 * (StockDocumentLine).
 *
 * <p>قواعد مشترک متدهای جست‌وجو:
 * <ul>
 *     <li>متدهای List در صورت نبود نتیجه، لیست خالی برمی‌گردانند.</li>
 *     <li>GreaterThan و LessThan مقایسه اکید هستند.</li>
 *     <li>پارامترها باید غیر null باشند.</li>
 * </ul>
 *
 * @see StockDocumentLine
 * @see //com.mftplus.inventory.core.model.StockDocument
 * @see //com.mftplus.inventory.core.model.Product
 * @since 1.0.0
 */
@Repository
public interface StockDocumentLineRepository
        extends JpaRepository<StockDocumentLine, UUID> {

    // region جست‌وجو بر اساس سند انبار

    List<StockDocumentLine> findAllByStockDocument_Id(UUID stockDocumentId);

    // endregion

    // region جست‌وجو بر اساس محصول

    List<StockDocumentLine> findAllByProduct_Id(UUID productId);

    // endregion

    // region جست‌وجو بر اساس سند و محصول

    List<StockDocumentLine> findAllByStockDocument_IdAndProduct_Id(
            UUID stockDocumentId,
            UUID productId
    );

    boolean existsByStockDocument_IdAndProduct_Id(
            UUID stockDocumentId,
            UUID productId
    );

    // endregion

    // region جست‌وجو بر اساس مقدار کالا

    List<StockDocumentLine> findAllByQuantity(BigDecimal quantity);

    List<StockDocumentLine> findAllByQuantityGreaterThan(
            BigDecimal quantity
    );

    List<StockDocumentLine> findAllByQuantityLessThan(
            BigDecimal quantity
    );

    // endregion

    // region جست‌وجو بر اساس بهای واحد

    List<StockDocumentLine> findAllByUnitCost(BigDecimal unitCost);

    List<StockDocumentLine> findAllByUnitCostGreaterThan(
            BigDecimal unitCost
    );

    List<StockDocumentLine> findAllByUnitCostLessThan(
            BigDecimal unitCost
    );

    // endregion

    // region جست‌وجو بر اساس تاریخ سند

    List<StockDocumentLine> findAllByStockDocument_DocumentDate(
            java.time.LocalDate documentDate
    );

    List<StockDocumentLine> findAllByStockDocument_DocumentDateBetween(
            java.time.LocalDate startDate,
            java.time.LocalDate endDate
    );

    // endregion
}
