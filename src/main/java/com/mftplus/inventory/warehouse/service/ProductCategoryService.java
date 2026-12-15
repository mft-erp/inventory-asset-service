package com.mftplus.inventory.warehouse.service;

import com.mftplus.inventory.warehouse.model.ProductCategory;
import com.mftplus.inventory.warehouse.repository.ProductCategoryRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت دسته‌بندی محصولات (ProductCategory).
 *
 * @see ProductCategory
 * @see ProductCategoryRepository
 * @since 1.0.0
 */
@Service
@Transactional
@RequiredArgsConstructor
public class ProductCategoryService {

    private final ProductCategoryRepository productCategoryRepository;

    // region عملیات اصلی CRUD

    public ProductCategory save(ProductCategory category) {
        return productCategoryRepository.save(category);
    }

    public List<ProductCategory> saveAll(List<ProductCategory> categories) {
        return productCategoryRepository.saveAll(categories);
    }

    public ProductCategory update(ProductCategory category) {
        return productCategoryRepository.save(category);
    }

    public List<ProductCategory> updateAll(List<ProductCategory> categories) {
        return productCategoryRepository.saveAll(categories);
    }

    public void delete(UUID id) {
        productCategoryRepository.deleteById(id);
    }

    public void deleteAllById(List<UUID> ids) {
        productCategoryRepository.deleteAllById(ids);
    }

    // endregion

    // region جست‌وجوی عمومی

    @Transactional(readOnly = true)
    public ProductCategory findById(UUID id) {
        return productCategoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "ProductCategory not found with id: " + id
                ));
    }

    @Transactional(readOnly = true)
    public List<ProductCategory> findAll() {
        return productCategoryRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<ProductCategory> findAllAndPaging(int page, int size) {
        return productCategoryRepository.findAll(PageRequest.of(page, size))
                .getContent();
    }

    // endregion

    // region جست‌وجو بر اساس نام دسته‌بندی

    @Transactional(readOnly = true)
    public ProductCategory findByName(String name) {
        return productCategoryRepository.findByName(name)
                .orElseThrow(() -> new EntityNotFoundException(
                        "ProductCategory not found with name: " + name
                ));
    }

    @Transactional(readOnly = true)
    public boolean existsByName(String name) {
        return productCategoryRepository.existsByName(name);
    }

    @Transactional(readOnly = true)
    public boolean existsByNameIgnoreCase(String name) {
        return productCategoryRepository.existsByNameIgnoreCase(name);
    }

    @Transactional(readOnly = true)
    public List<ProductCategory> findAllByNameIgnoreCase(String name) {
        return productCategoryRepository.findAllByNameIgnoreCase(name);
    }

    @Transactional(readOnly = true)
    public List<ProductCategory> findAllByNameContainingIgnoreCase(String name) {
        return productCategoryRepository.findAllByNameContainingIgnoreCase(name);
    }

    // endregion

    // region جست‌وجو بر اساس محصولات

    @Transactional(readOnly = true)
    public List<ProductCategory> findAllByProductsIsNotEmpty() {
        return productCategoryRepository.findAllByProductsIsNotEmpty();
    }

    @Transactional(readOnly = true)
    public List<ProductCategory> findAllByProductsIsEmpty() {
        return productCategoryRepository.findAllByProductsIsEmpty();
    }

    // endregion
}
