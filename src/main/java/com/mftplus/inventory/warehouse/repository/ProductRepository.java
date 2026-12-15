package com.mftplus.inventory.warehouse.repository;

import com.mftplus.inventory.warehouse.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * مخزن دسترسی و مدیریت محصولات (Product).
 *
 * <p>قواعد مشترک متدهای جست‌وجو:
 * <ul>
 *     <li>متدهای List در صورت نبود نتیجه، لیست خالی برمی‌گردانند.</li>
 *     <li>پارامترها باید غیر null باشند.</li>
 * </ul>
 *
 * @see Product
 * @see //com.mftplus.inventory.core.model.ProductCategory
 * @since 1.0.0
 */
@Repository
public interface ProductRepository
        extends JpaRepository<Product, UUID> {

    // region جست‌وجو بر اساس شناسه کالا (SKU)

    Optional<Product> findBySku(String sku);

    boolean existsBySku(String sku);

    // endregion

    // region جست‌وجو بر اساس نام محصول

    List<Product> findAllByName(String name);

    List<Product> findAllByNameIgnoreCase(String name);

    List<Product> findAllByNameContainingIgnoreCase(String name);

    // endregion

    // region جست‌وجو بر اساس واحد اندازه‌گیری

    List<Product> findAllByUnit(String unit);

    // endregion

    // region جست‌وجو بر اساس دسته‌بندی

    List<Product> findAllByCategory_Id(UUID categoryId);

    List<Product> findAllByCategory_Name(String categoryName);

    boolean existsByCategory_Id(UUID categoryId);

    // endregion

    // region جست‌وجو بر اساس وضعیت فعالیت

    List<Product> findAllByActiveTrue();

    List<Product> findAllByActiveFalse();

    // endregion

    // region جست‌وجو بر اساس نوع محصول

    List<Product> findAllByTrackAsAssetTrue();

    List<Product> findAllByTrackAsAssetFalse();

    // endregion

    // region ترکیب فیلترها

    List<Product> findAllByCategory_IdAndActiveTrue(UUID categoryId);

    List<Product> findAllByCategory_IdAndActiveFalse(UUID categoryId);

    List<Product> findAllByTrackAsAssetTrueAndActiveTrue();

    // endregion

    // region جست‌وجو بر اساس گردش و موجودی

    List<Product> findAllByInventoryBalancesIsNotEmpty();

    List<Product> findAllByInventoryBalancesIsEmpty();

    List<Product> findAllByStockDocumentLinesIsNotEmpty();

    List<Product> findAllByStockDocumentLinesIsEmpty();

    // endregion
}