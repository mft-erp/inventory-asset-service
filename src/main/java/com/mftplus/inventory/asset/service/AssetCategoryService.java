package com.mftplus.inventory.asset.service;

import com.mftplus.inventory.asset.exception.AssetCategoryNotFoundException;
import com.mftplus.inventory.asset.model.AssetCategory;
import com.mftplus.inventory.asset.repository.AssetCategoryRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * سرویس مدیریت دسته‌بندی دارایی‌ها.
 *
 * این کلاس عملیات مدیریتی مربوط به دسته‌بندی دارایی‌ها را انجام می‌دهد.
 *
 * @see AssetCategoryRepository
 * @see AssetCategory
 */
@Service
@Transactional
public class AssetCategoryService {

    // region زیرساخت

    private final AssetCategoryRepository repository;

    public AssetCategoryService(AssetCategoryRepository repository) {
        this.repository = repository;
    }

    // endregion

    // region عملیات CRUD

    public void save(AssetCategory category) {
        repository.save(category);
    }

    public List<AssetCategory> saveAll(Iterable<AssetCategory> categories) {
        return repository.saveAll(categories);
    }

    public void update(AssetCategory category) {
        repository.save(category);
    }

    public List<AssetCategory> updateAll(Iterable<AssetCategory> categories) {
        return repository.saveAll(categories);
    }

    public void delete(UUID id) {
        AssetCategory category = findById(id);
        category.setDeleted(true);
        repository.save(category);
    }

    public void deleteAllById(Iterable<UUID> ids) {
        for (UUID id : ids) {
            delete(id);
        }
    }

    @Transactional(readOnly = true)
    public AssetCategory findById(UUID id) {
        return repository.findById(id).orElseThrow(
                () -> new AssetCategoryNotFoundException(id)
        );
    }

    @Transactional(readOnly = true)
    public List<AssetCategory> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public List<AssetCategory> findAllAndPaging(int page, int size) {
        return repository.findAll(PageRequest.of(page, size)).getContent();
    }

    // endregion

    // region جست‌وجو بر اساس نام

    @Transactional(readOnly = true)
    public AssetCategory findByName(String name) {
        return repository.findByName(name).orElseThrow(
                () -> new AssetCategoryNotFoundException(
                        "Asset category with name " + name + " not found"
                )
        );
    }

    @Transactional(readOnly = true)
    public boolean existsByName(String name) {
        return repository.existsByName(name);
    }

    @Transactional(readOnly = true)
    public List<AssetCategory> findAllByNameContaining(String name) {
        return repository.findAllByNameContaining(name);
    }

    @Transactional(readOnly = true)
    public List<AssetCategory> findAllByNameContainingIgnoreCase(String name) {
        return repository.findAllByNameContainingIgnoreCase(name);
    }

    // endregion

    // region جست‌وجو بر اساس دارایی‌های مرتبط

    @Transactional(readOnly = true)
    public List<AssetCategory> findAllByAssetsIsNotEmpty() {
        return repository.findAllByAssetsIsNotEmpty();
    }

    @Transactional(readOnly = true)
    public List<AssetCategory> findAllByAssetsIsEmpty() {
        return repository.findAllByAssetsIsEmpty();
    }

    // endregion
}