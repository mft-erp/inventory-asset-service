package com.mftplus.inventory.warehouse.enums;

/**
 * انواع اسناد قابل ثبت در سیستم انبارداری را مشخص می‌کند.
 *
 * <p>این مقدار در StockDocument ذخیره می‌شود.
 *
 * @see //com.mftplus.inventory.core.model.StockDocument;
 * @since 1.0.0
 */
public enum StockDocumentType {

    /**
     * سند ورود کالا به انبار.
     */
    INBOUND,

    /**
     * سند خروج کالا از انبار.
     */
    OUTBOUND,

    /**
     * سند انتقال کالا بین انبارها.
     */
    TRANSFER,

    /**
     * سند اصلاح موجودی انبار.
     */
    ADJUSTMENT
}