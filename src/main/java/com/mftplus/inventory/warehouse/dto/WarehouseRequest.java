package com.mftplus.inventory.warehouse.dto;

import java.util.UUID;

/**
 * اطلاعات مورد نیاز برای ثبت یا ویرایش انبار.
 *
 * @param code کد اختصاصی انبار
 * @param name نام انبار
 * @param address آدرس انبار
 * @param managerEmployeeId شناسه کارمند مدیر انبار
 */
public record WarehouseRequest(
        String code,
        String name,
        String address,
        UUID managerEmployeeId
) {
}