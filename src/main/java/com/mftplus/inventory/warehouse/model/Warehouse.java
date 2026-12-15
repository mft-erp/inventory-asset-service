package com.mftplus.inventory.warehouse.model;

import com.mftplus.inventory.core.model.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;
import java.util.UUID;

/**
 * اطلاعات مربوط به انبارهای سازمان را نگهداری می‌کند.
 *
 * <p>شامل کد، نام، آدرس و شناسه کارمند مسئول انبار است.
 *
 * <p>هر انبار می‌تواند دارای چندین رکورد موجودی باشد و در اسناد
 * انبار به‌عنوان انبار مبدأ یا مقصد مورد استفاده قرار گیرد.
 *
 * <p>ویژگی‌های مشترک موجودیت‌ها را از BaseEntity به ارث می‌برد.
 *
 * @author Mohadese Saeedi
 * @since 1.0.0
 */
@Entity
@Table(name = "warehouses")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Warehouse extends BaseEntity {

    /**
     * کد اختصاصی انبار.
     */
    @Column(nullable = false)
    private String code;

    /**
     * نام انبار.
     */
    @Column(nullable = false)
    private String name;

    /**
     * آدرس انبار.
     */
    @Column
    private String address;

    /**
     * شناسه کارمند مدیر انبار (شناسه ساده است، نه رابطه JPA).
     */
    @Column(name = "manager_employee_id")
    private UUID managerEmployeeId;

    /**
     * لیست موجودی‌های ثبت‌شده در این انبار.
     *
     * <p>مالک رابطه InventoryBalance است.
     */
    @OneToMany(mappedBy = "warehouse")
    private List<InventoryBalance> inventoryBalances;

    /**
     * اسنادی که این انبار به‌عنوان انبار مبدأ در آن‌ها ثبت شده است.
     *
     * <p>مالک رابطه StockDocument است.
     */
    @OneToMany(mappedBy = "sourceWarehouse")
    private List<StockDocument> sourceDocuments;

    /**
     * اسنادی که این انبار به‌عنوان انبار مقصد در آن‌ها ثبت شده است.
     *
     * <p>مالک رابطه StockDocument است.
     */
    @OneToMany(mappedBy = "destinationWarehouse")
    private List<StockDocument> destinationDocuments;
}