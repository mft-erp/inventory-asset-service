package com.mftplus.inventory.asset.enums;

/**
 * وضعیت‌های قابل استفاده برای دارایی‌های سازمان را مشخص می‌کند.
 *
 * <p>این مقادیر در موجودیت {@link com.mftplus.inventory.asset.model.Asset}
 * ذخیره می‌شوند.
 *
 * @author Mohadese Saeedi
 * @see com.mftplus.inventory.asset.model.Asset
 * @since 1.0.0
 */
public enum AssetStatus {

    /**
     * دارایی آماده تخصیص است.
     */
    AVAILABLE,

    /**
     * دارایی به یک کارمند تخصیص داده شده است.
     */
    ASSIGNED,

    /**
     * دارایی در حال تعمیر یا نگهداری است.
     */
    UNDER_MAINTENANCE,

    /**
     * دارایی آسیب دیده است.
     */
    DAMAGED,

    /**
     * دارایی مفقود شده است.
     */
    LOST,

    /**
     * دارایی از چرخه استفاده خارج شده است.
     */
    RETIRED
}