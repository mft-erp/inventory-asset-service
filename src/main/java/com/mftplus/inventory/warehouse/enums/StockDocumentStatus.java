package com.mftplus.inventory.warehouse.enums;

/**
 * وضعیت بررسی و گردش کار اسناد انبار را مشخص می‌کند.
 *
 * <p>این مقدار در StockDocument ذخیره می‌شود.
 *
 * @see //com.mftplus.inventory.core.model.StockDocument
 * @since 1.0.0
 */
public enum StockDocumentStatus {

    /**
     * سند در وضعیت پیش‌نویس قرار دارد.
     */
    DRAFT,

    /**
     * سند تأیید شده است.
     */
    CONFIRMED,

    /**
     * سند لغو شده است.
     */
    CANCELLED
}