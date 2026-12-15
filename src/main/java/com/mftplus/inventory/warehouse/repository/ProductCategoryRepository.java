package com.mftplus.inventory.warehouse.repository;

import com.mftplus.inventory.warehouse.model.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت دسته‌بندی محصولات (ProductCategory).
 *
 * <p>قواعد مشترک متدهای جست‌وجو:
 * <ul>
 *     <li>متدهای List در صورت نبود نتیجه، لیست خالی برمی‌گردانند.</li>
 *     <li>پارامترها باید غیر null باشند.</li>
 * </ul>
 *
 * @see ProductCategory
 * @since 1.0.0
 */
@Repository
public interface ProductCategoryRepository
        extends JpaRepository<ProductCategory, UUID> {

    // region جست‌وجو بر اساس نام دسته‌بندی

    Optional<ProductCategory> findByName(String name);

    boolean existsByName(String name);

    boolean existsByNameIgnoreCase(String name);

    List<ProductCategory> findAllByNameIgnoreCase(String name);

    List<ProductCategory> findAllByNameContainingIgnoreCase(String name);

    // endregion

    // region جست‌وجو بر اساس محصولات

    List<ProductCategory> findAllByProductsIsNotEmpty();

    List<ProductCategory> findAllByProductsIsEmpty();

    // endregion
}
