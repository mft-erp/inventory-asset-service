package com.mftplus.inventory.warehouse.dto;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * اطلاعات مورد نیاز برای ثبت یا ویرایش موجودی محصول در انبار.
 *
 * @param quantity مقدار موجودی فعلی
 * @param minimumStock حداقل موجودی مجاز
 * @param warehouseId شناسه انبار
 * @param productId شناسه محصول
 */
public record InventoryBalanceRequest(
        BigDecimal quantity,
        BigDecimal minimumStock,
        UUID warehouseId,
        UUID productId
) {
}