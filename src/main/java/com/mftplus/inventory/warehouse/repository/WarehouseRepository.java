package com.mftplus.inventory.warehouse.repository;

import com.mftplus.inventory.warehouse.model.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت اطلاعات انبارها (Warehouse).
 *
 * <p>قواعد مشترک متدهای جست‌وجو:
 * <ul>
 *     <li>متدهای List در صورت نبود نتیجه، لیست خالی برمی‌گردانند.</li>
 *     <li>پارامترها باید غیر null باشند.</li>
 * </ul>
 *
 * @see Warehouse
 * @since 1.0.0
 */
@Repository
public interface WarehouseRepository
        extends JpaRepository<Warehouse, UUID> {

    // region جست‌وجو بر اساس کد انبار

    Optional<Warehouse> findByCode(String code);

    boolean existsByCode(String code);

    // endregion

    // region جست‌وجو بر اساس نام انبار

    List<Warehouse> findAllByName(String name);

    List<Warehouse> findAllByNameIgnoreCase(String name);

    List<Warehouse> findAllByNameContainingIgnoreCase(String name);

    // endregion

    // region جست‌وجو بر اساس آدرس

    List<Warehouse> findAllByAddressContainingIgnoreCase(String address);

    // endregion

    // region جست‌وجو بر اساس مدیر انبار

    List<Warehouse> findAllByManagerEmployeeId(UUID employeeId);

    boolean existsByManagerEmployeeId(UUID employeeId);

    // endregion

    // region جست‌وجو بر اساس موجودی انبار

    List<Warehouse> findAllByInventoryBalancesIsNotEmpty();

    List<Warehouse> findAllByInventoryBalancesIsEmpty();

    // endregion

    // region جست‌وجو بر اساس اسناد انبار

    List<Warehouse> findAllBySourceDocumentsIsNotEmpty();

    List<Warehouse> findAllByDestinationDocumentsIsNotEmpty();

    // endregion
}
