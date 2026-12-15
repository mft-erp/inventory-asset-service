package com.mftplus.inventory.asset.repository;

import com.mftplus.inventory.asset.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * مخزن دسترسی به اطلاعات محصولات مرتبط با دارایی‌ها ({@link Product}).
 *
 * @author Mohadese Saeedi
 * @since 1.0.0
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
}