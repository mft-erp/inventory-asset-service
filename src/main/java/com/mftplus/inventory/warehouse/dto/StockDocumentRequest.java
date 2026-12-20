package com.mftplus.inventory.warehouse.dto;

import com.mftplus.inventory.warehouse.enums.StockDocumentStatus;
import com.mftplus.inventory.warehouse.enums.StockDocumentType;

import java.time.LocalDate;
import java.util.UUID;

/**
 * اطلاعات مورد نیاز برای ثبت یا ویرایش سند انبار.
 *
 * @param documentNumber شماره سند
 * @param type نوع سند
 * @param status وضعیت سند
 * @param documentDate تاریخ سند
 * @param createdByUserId شناسه کاربر ایجادکننده
 * @param description توضیحات
 * @param sourceWarehouseId شناسه انبار مبدأ
 * @param destinationWarehouseId شناسه انبار مقصد
 */
public record StockDocumentRequest(
        String documentNumber,
        StockDocumentType type,
        StockDocumentStatus status,
        LocalDate documentDate,
        UUID createdByUserId,
        String description,
        UUID sourceWarehouseId,
        UUID destinationWarehouseId
) {
}