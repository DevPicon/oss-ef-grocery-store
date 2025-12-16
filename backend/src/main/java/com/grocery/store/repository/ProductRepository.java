package com.grocery.store.repository;

import com.grocery.store.entity.Product;
import com.grocery.store.enums.ProductType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByTipo(ProductType tipo);

    List<Product> findByPrecioCostoLessThan(BigDecimal precio);
}
