package com.ra.repository;


import com.ra.model.entity.ProductCart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductCartRepository extends JpaRepository<ProductCart, Long> {
    public ProductCart findProductCartByProductId(long productId);
}
