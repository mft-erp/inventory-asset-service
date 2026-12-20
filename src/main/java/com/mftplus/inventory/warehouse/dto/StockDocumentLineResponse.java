package com.mftplus.inventory.warehouse.dto;

import com.mftplus.inventory.warehouse.model.StockDocumentLine;
import java.math.BigDecimal;
import java.util.UUID;

/**
 * پاسخ API برای اطلاعات ردیف سند انبار.
 *
 * @param id شناسه ردیف سند
 * @param isDeleted وضعیت حذف منطقی
 * @param quantity مقدار محصول
 * @param unitCost قیمت واحد
 * @param description توضیحات
 * @param stockDocumentId شناسه سند انبار
 * @param productId شناسه محصول
 */
public record StockDocumentLineResponse(
        UUID id,
        boolean isDeleted,
        BigDecimal quantity,
        BigDecimal unitCost,
        String description,
        UUID stockDocumentId,
        UUID productId
) {
    public static StockDocumentLineResponse from(StockDocumentLine stockDocumentLine) {
        return new StockDocumentLineResponse(
                stockDocumentLine.getId(),
                stockDocumentLine.isDeleted(),
                stockDocumentLine.getQuantity(),
                stockDocumentLine.getUnitCost(),
                stockDocumentLine.getDescription(),
                stockDocumentLine.getStockDocument().getId(),
                stockDocumentLine.getProduct().getId()
        );
    }
}