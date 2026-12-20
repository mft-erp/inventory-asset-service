package com.mftplus.inventory.asset.dto;

import com.mftplus.inventory.asset.model.StockDocumentLine;

import java.util.List;
import java.util.UUID;

/**
 * پاسخ API برای ردیف سند انبار مرتبط با دارایی‌ها.
 *
 * @param id شناسه ردیف سند
 * @param isDeleted وضعیت حذف منطقی
 * @param assetIds شناسه دارایی‌های مرتبط
 */
public record StockDocumentLineResponse(
        UUID id,
        boolean isDeleted,
        List<UUID> assetIds
) {
    public static StockDocumentLineResponse from(StockDocumentLine stockDocumentLine) {
        return new StockDocumentLineResponse(
                stockDocumentLine.getId(),
                stockDocumentLine.isDeleted(),
                stockDocumentLine.getAssets()
                        .stream()
                        .map(asset -> asset.getId())
                        .toList()
        );
    }
}