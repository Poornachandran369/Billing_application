package com.poorna.store_billing.repository;


import com.poorna.store_billing.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;
import java.util.List;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {


     boolean existsBySku(String sku);

     List<Product> findByProductNameContainingIgnoreCase(
             String productName, Pageable pageable);
     }
