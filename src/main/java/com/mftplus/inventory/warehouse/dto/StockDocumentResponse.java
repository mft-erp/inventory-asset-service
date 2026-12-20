package com.mftplus.inventory.warehouse.dto;

import com.mftplus.inventory.warehouse.enums.StockDocumentStatus;
import com.mftplus.inventory.warehouse.enums.StockDocumentType;
import com.mftplus.inventory.warehouse.model.StockDocument;

import java.time.LocalDate;
import java.util.UUID;

/**
 * پاسخ API برای اطلاعات سند انبار.
 *
 * @param id شناسه سند
 * @param isDeleted وضعیت حذف منطقی
 * @param documentNumber شماره سند
 * @param type نوع سند
 * @param status وضعیت سند
 * @param documentDate تاریخ سند
 * @param createdByUserId شناسه ایجادکننده
 * @param description توضیحات
 * @param sourceWarehouseId شناسه انبار مبدأ
 * @param destinationWarehouseId شناسه انبار مقصد
 */
public record StockDocumentResponse(
        UUID id,
        boolean isDeleted,
        String documentNumber,
        StockDocumentType type,
        StockDocumentStatus status,
        LocalDate documentDate,
        UUID createdByUserId,
        String description,
        UUID sourceWarehouseId,
        UUID destinationWarehouseId
) {
    public static StockDocumentResponse from(StockDocument stockDocument) {
        return new StockDocumentResponse(
                stockDocument.getId(),
                stockDocument.isDeleted(),
                stockDocument.getDocumentNumber(),
                stockDocument.getType(),
                stockDocument.getStatus(),
                stockDocument.getDocumentDate(),
                stockDocument.getCreatedByUserId(),
                stockDocument.getDescription(),
                stockDocument.getSourceWarehouse() == null
                        ? null : stockDocument.getSourceWarehouse().getId(),
                stockDocument.getDestinationWarehouse() == null
                        ? null : stockDocument.getDestinationWarehouse().getId()
        );
    }
}