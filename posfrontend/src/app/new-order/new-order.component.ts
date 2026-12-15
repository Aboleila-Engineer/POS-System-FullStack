
import { Component, OnInit } from '@angular/core';
import { ApiService } from '../services/api.service';
import { Product } from '../models/product';
import { Order } from '../models/order';

interface CartLine {
  product: Product;
  quantity: number;
}

@Component({
  selector: 'app-new-order',
  templateUrl: './new-order.component.html',
  styleUrls: ['./new-order.component.css']
})
export class NewOrderComponent implements OnInit {

  products: Product[] = [];
  filtered: Product[] = [];
  cart: CartLine[] = [];
  searchTerm = '';
  barcodeInput = '';
  loading = false;
  saving = false;
  errorMessage = '';
  successMessage = '';

  constructor(private api: ApiService) { }

  ngOnInit(): void {
    this.loadProducts();
  }

  loadProducts(): void {
    this.loading = true;
    this.errorMessage = '';
    this.api.getProducts().subscribe({
      next: (data) => {
        this.products = data;
        this.applyFilter();
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'Could not load products. Make sure the backend is running.';
        this.loading = false;
      }
    });
  }

  applyFilter(): void {
    const term = this.searchTerm.trim().toLowerCase();
    if (!term) {
      this.filtered = this.products;
      return;
    }
    this.filtered = this.products.filter(p =>
      p.product_name.toLowerCase().includes(term)
    );
  }

  onSearchChange(): void {
    this.applyFilter();
  }

  scanBarcode(): void {
    const code = this.barcodeInput.trim();
    if (!code) {
      return;
    }
    const found = this.products.find(p => p.barcode === code);
    if (found) {
      this.addToCart(found);
      this.barcodeInput = '';
    } else {
      this.errorMessage = 'No product with barcode ' + code;
    }
  }

  addToCart(product: Product): void {
    this.errorMessage = '';
    this.successMessage = '';
    const line = this.cart.find(l => l.product.product_id === product.product_id);
    if (line) {
      line.quantity += 1;
    } else {
      this.cart.push({ product: product, quantity: 1 });
    }
  }

  increase(line: CartLine): void {
    line.quantity += 1;
  }

  decrease(line: CartLine): void {
    if (line.quantity > 1) {
      line.quantity -= 1;
    } else {
      this.remove(line);
    }
  }

  remove(line: CartLine): void {
    this.cart = this.cart.filter(l => l !== line);
  }

  get cartCount(): number {
    return this.cart.reduce((sum, l) => sum + l.quantity, 0);
  }

  get total(): number {
    return this.cart.reduce(
      (sum, l) => sum + Number(l.product.product_price) * l.quantity,
      0
    );
  }

  priceOf(product: Product): number {
    return Number(product.product_price);
  }

  saveOrder(): void {
    if (this.cart.length === 0) {
      return;
    }
    this.saving = true;
    this.errorMessage = '';
    this.successMessage = '';

    const items: { product_id: number; productprice: number }[] = [];
    for (const line of this.cart) {
      for (let i = 0; i < line.quantity; i++) {
        items.push({
          product_id: line.product.product_id,
          productprice: Number(line.product.product_price)
        });
      }
    }

    this.api.saveOrder(items).subscribe({
      next: (order: Order) => {
        this.successMessage = 'Order #' + order.order_id + ' saved. Total ' + order.total.toFixed(2);
        this.cart = [];
        this.barcodeInput = '';
        this.saving = false;
      },
      error: () => {
        this.errorMessage = 'Could not save the order.';
        this.saving = false;
      }
    });
  }
}
