package com.myproducts.productcatalog;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// 1. This interface extends JpaRepository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // 2. This is our custom search method
    List<Product> findByProductNameContainingIgnoreCaseOrBrandContainingIgnoreCaseOrCategoryContainingIgnoreCase(String nameKeyword, String brandKeyword, String categoryKeyword);

}