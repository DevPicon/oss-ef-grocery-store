package com.grocery.store.config;

import com.grocery.store.entity.Product;
import com.grocery.store.enums.ProductType;
import com.grocery.store.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        productRepository.save(new Product("P001", "Coca Cola 2L", new BigDecimal("5.50"), 25, ProductType.GASEOSAS));
        productRepository.save(new Product("P002", "Inca Kola 1.5L", new BigDecimal("4.80"), 15, ProductType.GASEOSAS));
        productRepository.save(new Product("P003", "Pepsi 2L", new BigDecimal("5.00"), 30, ProductType.GASEOSAS));
        productRepository.save(new Product("P004", "Sprite 1L", new BigDecimal("3.50"), 18, ProductType.GASEOSAS));

        productRepository.save(new Product("P005", "Leche Gloria 1L", new BigDecimal("4.20"), 22, ProductType.LACTEOS));
        productRepository.save(new Product("P006", "Yogurt Gloria 1L", new BigDecimal("6.50"), 12, ProductType.LACTEOS));
        productRepository.save(new Product("P007", "Mantequilla Laive 200g", new BigDecimal("8.00"), 28, ProductType.LACTEOS));
        productRepository.save(new Product("P008", "Queso Fresco Laive 500g", new BigDecimal("12.00"), 10, ProductType.LACTEOS));

        productRepository.save(new Product("P009", "Atun Florida 170g", new BigDecimal("4.50"), 35, ProductType.CONSERVAS));
        productRepository.save(new Product("P010", "Durazno en Almibar 820g", new BigDecimal("7.80"), 20, ProductType.CONSERVAS));
        productRepository.save(new Product("P011", "Aceitunas Bells 180g", new BigDecimal("5.20"), 16, ProductType.CONSERVAS));
        productRepository.save(new Product("P012", "Esparragos Verdes 425g", new BigDecimal("9.50"), 8, ProductType.CONSERVAS));

        System.out.println("Data inicial cargada: 12 productos");
    }
}
