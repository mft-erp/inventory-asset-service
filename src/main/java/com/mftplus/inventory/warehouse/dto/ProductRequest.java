package com.mftplus.inventory.warehouse.dto;

import java.util.UUID;

/**
 * اطلاعات مورد نیاز برای ثبت یا ویرایش محصول.
 *
 * @param sku شناسه اختصاصی کالا
 * @param name نام محصول
 * @param unit واحد اندازه‌گیری
 * @param trackAsAsset قابلیت ردیابی به‌عنوان دارایی
 * @param active وضعیت فعال بودن محصول
 * @param categoryId شناسه دسته‌بندی محصول
 */
public record ProductRequest(
        String sku,
        String name,
        String unit,
        Boolean trackAsAsset,
        Boolean active,
        UUID categoryId
) {
}