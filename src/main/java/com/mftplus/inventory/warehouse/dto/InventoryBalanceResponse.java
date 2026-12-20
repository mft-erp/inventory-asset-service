package com.mftplus.inventory.warehouse.dto;

import com.mftplus.inventory.warehouse.model.InventoryBalance;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * پاسخ API برای اطلاعات موجودی محصول در انبار.
 *
 * @param id شناسه موجودی
 * @param isDeleted وضعیت حذف منطقی
 * @param quantity مقدار موجودی
 * @param minimumStock حداقل موجودی
 * @param warehouseId شناسه انبار
 * @param productId شناسه محصول
 */
public record InventoryBalanceResponse(
        UUID id,
        boolean isDeleted,
        BigDecimal quantity,
        BigDecimal minimumStock,
        UUID warehouseId,
        UUID productId
) {
    public static InventoryBalanceResponse from(InventoryBalance inventoryBalance) {
        return new InventoryBalanceResponse(
                inventoryBalance.getId(),
                inventoryBalance.isDeleted(),
                inventoryBalance.getQuantity(),
                inventoryBalance.getMinimumStock(),
                inventoryBalance.getWarehouse().getId(),
                inventoryBalance.getProduct().getId()
        );
    }
}