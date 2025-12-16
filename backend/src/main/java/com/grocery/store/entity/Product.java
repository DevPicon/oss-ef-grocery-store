package com.grocery.store.entity;

import com.grocery.store.enums.ProductType;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigo;

    @Column(nullable = false)
    private String descripcion;

    @Column(nullable = false)
    private BigDecimal precioCosto;

    @Column(nullable = false)
    private Integer stock;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductType tipo;

    public Product() {
    }

    public Product(String codigo, String descripcion, BigDecimal precioCosto, Integer stock, ProductType tipo) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precioCosto = precioCosto;
        this.stock = stock;
        this.tipo = tipo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecioCosto() {
        return precioCosto;
    }

    public void setPrecioCosto(BigDecimal precioCosto) {
        this.precioCosto = precioCosto;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public ProductType getTipo() {
        return tipo;
    }

    public void setTipo(ProductType tipo) {
        this.tipo = tipo;
    }

    public BigDecimal calcularPrecioConIGV() {
        BigDecimal igv = precioCosto.multiply(new BigDecimal("0.18"));
        return precioCosto.add(igv);
    }

    public BigDecimal calcularPrecioConDescuento() {
        if (stock > 20) {
            BigDecimal descuento = precioCosto.multiply(new BigDecimal("0.10"));
            return precioCosto.subtract(descuento);
        }
        return precioCosto;
    }

    public BigDecimal calcularPrecioFinal() {
        BigDecimal precioConDescuento = calcularPrecioConDescuento();
        BigDecimal igv = precioConDescuento.multiply(new BigDecimal("0.18"));
        return precioConDescuento.add(igv);
    }
}
