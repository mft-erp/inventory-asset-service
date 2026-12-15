package com.mftplus.inventory.warehouse.repository;


import com.mftplus.inventory.warehouse.model.InventoryBalance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت موجودی محصولات در انبارها
 * (InventoryBalance).
 *
 * <p>قواعد مشترک متدهای جست‌وجو:
 * <ul>
 *     <li>متدهای List در صورت نبود نتیجه، لیست خالی برمی‌گردانند.</li>
 *     <li>GreaterThan و LessThan مقایسه اکید هستند.</li>
 *     <li>پارامترها باید غیر null باشند.</li>
 * </ul>
 *
 * @see InventoryBalance
 * @see //com.mftplus.inventory.core.model.Warehouse
 * @see //com.mftplus.inventory.core.model.Product
 * @since 1.0.0
 */
@Repository
public interface InventoryBalanceRepository
        extends JpaRepository<InventoryBalance, UUID> {

    // region جست‌وجو بر اساس انبار

    List<InventoryBalance> findAllByWarehouse_Id(UUID warehouseId);

    // endregion

    // region جست‌وجو بر اساس محصول

    List<InventoryBalance> findAllByProduct_Id(UUID productId);

    // endregion

    // region جست‌وجو بر اساس انبار و محصول

    List<InventoryBalance> findAllByWarehouse_IdAndProduct_Id(
            UUID warehouseId,
            UUID productId
    );

    boolean existsByWarehouse_IdAndProduct_Id(
            UUID warehouseId,
            UUID productId
    );

    // endregion

    // region جست‌وجو بر اساس مقدار موجودی

    List<InventoryBalance> findAllByQuantity(BigDecimal quantity);

    List<InventoryBalance> findAllByQuantityGreaterThan(
            BigDecimal quantity
    );

    List<InventoryBalance> findAllByQuantityLessThan(
            BigDecimal quantity
    );

    // endregion

    // region جست‌وجو بر اساس حداقل موجودی

    List<InventoryBalance> findAllByMinimumStock(BigDecimal minimumStock);

    List<InventoryBalance> findAllByMinimumStockGreaterThan(
            BigDecimal minimumStock
    );

    // endregion

    // region جست‌وجو بر اساس انبار و موجودی

    List<InventoryBalance> findAllByWarehouse_IdAndQuantityLessThan(
            UUID warehouseId,
            BigDecimal quantity
    );

    // endregion
}
