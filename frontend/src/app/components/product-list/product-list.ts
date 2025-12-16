import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatTableModule } from '@angular/material/table';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatSelectModule } from '@angular/material/select';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatChipsModule } from '@angular/material/chips';

import { Product, ProductType } from '../../models/product.model';
import { ProductService } from '../../services/product.service';

@Component({
  selector: 'app-product-list',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatTableModule,
    MatFormFieldModule,
    MatSelectModule,
    MatInputModule,
    MatButtonModule,
    MatCardModule,
    MatChipsModule
  ],
  templateUrl: './product-list.html',
  styleUrl: './product-list.css',
})
export class ProductList implements OnInit {
  products: Product[] = [];
  displayedColumns: string[] = ['codigo', 'descripcion', 'tipo', 'stock', 'precioCosto', 'descuento', 'precioSinImpuesto', 'igv', 'precioFinal'];

  productTypes = Object.values(ProductType);
  selectedType: ProductType | null = null;
  maxPrice: number | null = null;

  constructor(
    public productService: ProductService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit() {
    this.loadAllProducts();
  }

  loadAllProducts() {
    this.productService.getAllProducts().subscribe({
      next: (data) => {
        this.products = data;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Error loading products:', error);
      }
    });
  }

  filterByType() {
    if (this.selectedType) {
      this.productService.getProductsByTipo(this.selectedType).subscribe({
        next: (data) => {
          this.products = data;
          this.cdr.detectChanges();
        },
        error: (error) => {
          console.error('Error filtering by type:', error);
        }
      });
    } else {
      this.loadAllProducts();
    }
  }

  filterByPrice() {
    if (this.maxPrice && this.maxPrice > 0) {
      this.productService.getProductsByPrecio(this.maxPrice).subscribe({
        next: (data) => {
          this.products = data;
          this.cdr.detectChanges();
        },
        error: (error) => {
          console.error('Error filtering by price:', error);
        }
      });
    } else {
      this.loadAllProducts();
    }
  }

  clearFilters() {
    this.selectedType = null;
    this.maxPrice = null;
    this.loadAllProducts();
  }
}
