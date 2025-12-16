package com.grocery.store.service;

import com.grocery.store.entity.Product;
import com.grocery.store.enums.ProductType;
import com.grocery.store.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    public List<Product> findByTipo(ProductType tipo) {
        return productRepository.findByTipo(tipo);
    }

    public List<Product> findByPrecioCostoLessThan(BigDecimal precio) {
        return productRepository.findByPrecioCostoLessThan(precio);
    }
}
