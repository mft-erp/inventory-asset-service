package com.mftplus.inventory.warehouse.dto;

import com.mftplus.inventory.warehouse.model.Warehouse;

import java.util.UUID;

/**
 * پاسخ API برای اطلاعات انبار.
 *
 * @param id شناسه انبار
 * @param isDeleted وضعیت حذف منطقی
 * @param code کد انبار
 * @param name نام انبار
 * @param address آدرس انبار
 * @param managerEmployeeId شناسه مدیر انبار
 */
public record WarehouseResponse(
        UUID id,
        boolean isDeleted,
        String code,
        String name,
        String address,
        UUID managerEmployeeId
) {
    public static WarehouseResponse from(Warehouse warehouse) {
        return new WarehouseResponse(
                warehouse.getId(),
                warehouse.isDeleted(),
                warehouse.getCode(),
                warehouse.getName(),
                warehouse.getAddress(),
                warehouse.getManagerEmployeeId()
        );
    }
}
