package com.mftplus.inventory.warehouse.dto;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * اطلاعات مورد نیاز برای ثبت یا ویرایش ردیف سند انبار.
 *
 * @param quantity مقدار محصول
 * @param unitCost قیمت واحد
 * @param description توضیحات
 * @param stockDocumentId شناسه سند انبار
 * @param productId شناسه محصول
 */
public record StockDocumentLineRequest(
        BigDecimal quantity,
        BigDecimal unitCost,
        String description,
        UUID stockDocumentId,
        UUID productId
) {
}