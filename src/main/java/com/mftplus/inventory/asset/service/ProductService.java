package com.mftplus.inventory.asset.service;


import com.mftplus.inventory.asset.model.Product;
import com.mftplus.inventory.asset.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * سرویس مدیریت محصولات (Product).
 *
 * این کلاس عملیات مدیریتی مربوط به محصولات را انجام می‌دهد
 * و عملیات دیتابیس را به ProductRepository می‌سپارد.
 *
 * حذف محصولات به‌صورت نرم انجام می‌شود؛
 * یعنی مقدار فیلد deleted برابر true قرار می‌گیرد.
 *
 * @see Product
 * @see ProductRepository
 */
@Service
@Transactional
public class ProductService {

    // region زیرساخت

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // endregion

    // region عملیات CRUD

    public void save(Product product) {
        repository.save(product);
    }

    public List<Product> saveAll(Iterable<Product> products) {
        return repository.saveAll(products);
    }

    public void update(Product product) {
        repository.save(product);
    }

    public List<Product> updateAll(Iterable<Product> products) {
        return repository.saveAll(products);
    }

    /**
     * حذف نرم محصول بر اساس شناسه.
     */
    public void delete(UUID id) {
        Product product = findById(id);
        product.setDeleted(true);
        repository.save(product);
    }

    /**
     * حذف نرم چند محصول بر اساس شناسه‌ها.
     */
    public void deleteAllById(Iterable<UUID> ids) {
        for (UUID id : ids) {
            delete(id);
        }
    }

    @Transactional(readOnly = true)
    public Product findById(UUID id) {
        return repository.findById(id)
                .filter(product -> !product.isDeleted())
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Product not found with id: " + id
                        )
                );
    }

    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return repository.findAll()
                .stream()
                .filter(product -> !product.isDeleted())
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<Product> findAllAndPaging(int page, int size) {
        return repository.findAll(PageRequest.of(page, size))
                .getContent()
                .stream()
                .filter(product -> !product.isDeleted())
                .collect(Collectors.toList());
    }

    // endregion
}