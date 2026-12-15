package com.mftplus.inventory.warehouse.service;

import com.mftplus.inventory.warehouse.model.Product;
import com.mftplus.inventory.warehouse.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت محصولات (Product).
 *
 * @see Product
 * @see ProductRepository
 * @since 1.0.0
 */
@Service
@Transactional
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // region عملیات اصلی CRUD

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public List<Product> saveAll(List<Product> products) {
        return productRepository.saveAll(products);
    }

    public Product update(Product product) {
        return productRepository.save(product);
    }

    public List<Product> updateAll(List<Product> products) {
        return productRepository.saveAll(products);
    }

    public void delete(UUID id) {
        productRepository.deleteById(id);
    }

    public void deleteAllById(List<UUID> ids) {
        productRepository.deleteAllById(ids);
    }

    // endregion

    // region جست‌وجوی عمومی

    @Transactional(readOnly = true)
    public Product findById(UUID id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Product not found with id: " + id
                ));
    }

    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Product> findAllAndPaging(int page, int size) {
        return productRepository.findAll(PageRequest.of(page, size))
                .getContent();
    }

    // endregion

    // region جست‌وجو بر اساس شناسه کالا (SKU)

    @Transactional(readOnly = true)
    public Product findBySku(String sku) {
        return productRepository.findBySku(sku)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Product not found with SKU: " + sku
                ));
    }

    @Transactional(readOnly = true)
    public boolean existsBySku(String sku) {
        return productRepository.existsBySku(sku);
    }

    // endregion

    // region جست‌وجو بر اساس نام محصول

    @Transactional(readOnly = true)
    public List<Product> findAllByName(String name) {
        return productRepository.findAllByName(name);
    }

    @Transactional(readOnly = true)
    public List<Product> findAllByNameIgnoreCase(String name) {
        return productRepository.findAllByNameIgnoreCase(name);
    }

    @Transactional(readOnly = true)
    public List<Product> findAllByNameContainingIgnoreCase(String name) {
        return productRepository.findAllByNameContainingIgnoreCase(name);
    }

    // endregion

    // region جست‌وجو بر اساس واحد اندازه‌گیری

    @Transactional(readOnly = true)
    public List<Product> findAllByUnit(String unit) {
        return productRepository.findAllByUnit(unit);
    }

    // endregion

    // region جست‌وجو بر اساس دسته‌بندی

    @Transactional(readOnly = true)
    public List<Product> findAllByCategory_Id(UUID categoryId) {
        return productRepository.findAllByCategory_Id(categoryId);
    }

    @Transactional(readOnly = true)
    public List<Product> findAllByCategory_Name(String categoryName) {
        return productRepository.findAllByCategory_Name(categoryName);
    }

    @Transactional(readOnly = true)
    public boolean existsByCategory_Id(UUID categoryId) {
        return productRepository.existsByCategory_Id(categoryId);
    }

    // endregion

    // region جست‌وجو بر اساس وضعیت فعالیت

    @Transactional(readOnly = true)
    public List<Product> findAllByActiveTrue() {
        return productRepository.findAllByActiveTrue();
    }

    @Transactional(readOnly = true)
    public List<Product> findAllByActiveFalse() {
        return productRepository.findAllByActiveFalse();
    }

    // endregion

    // region جست‌وجو بر اساس نوع محصول

    @Transactional(readOnly = true)
    public List<Product> findAllByTrackAsAssetTrue() {
        return productRepository.findAllByTrackAsAssetTrue();
    }

    @Transactional(readOnly = true)
    public List<Product> findAllByTrackAsAssetFalse() {
        return productRepository.findAllByTrackAsAssetFalse();
    }

    // endregion

    // region ترکیب فیلترها

    @Transactional(readOnly = true)
    public List<Product> findAllByCategory_IdAndActiveTrue(UUID categoryId) {
        return productRepository.findAllByCategory_IdAndActiveTrue(categoryId);
    }

    @Transactional(readOnly = true)
    public List<Product> findAllByCategory_IdAndActiveFalse(UUID categoryId) {
        return productRepository.findAllByCategory_IdAndActiveFalse(categoryId);
    }

    @Transactional(readOnly = true)
    public List<Product> findAllByTrackAsAssetTrueAndActiveTrue() {
        return productRepository.findAllByTrackAsAssetTrueAndActiveTrue();
    }

    // endregion

    // region جست‌وجو بر اساس گردش و موجودی

    @Transactional(readOnly = true)
    public List<Product> findAllByInventoryBalancesIsNotEmpty() {
        return productRepository.findAllByInventoryBalancesIsNotEmpty();
    }

    @Transactional(readOnly = true)
    public List<Product> findAllByInventoryBalancesIsEmpty() {
        return productRepository.findAllByInventoryBalancesIsEmpty();
    }

    @Transactional(readOnly = true)
    public List<Product> findAllByStockDocumentLinesIsNotEmpty() {
        return productRepository.findAllByStockDocumentLinesIsNotEmpty();
    }

    @Transactional(readOnly = true)
    public List<Product> findAllByStockDocumentLinesIsEmpty() {
        return productRepository.findAllByStockDocumentLinesIsEmpty();
    }

    // endregion
}
