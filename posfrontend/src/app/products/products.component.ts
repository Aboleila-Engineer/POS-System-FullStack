
import { Component, OnInit } from '@angular/core';
import { ApiService } from '../services/api.service';
import { Product } from '../models/product';

@Component({
  selector: 'app-products',
  templateUrl: './products.component.html',
  styleUrls: ['./products.component.css']
})
export class ProductsComponent implements OnInit {

  products: Product[] = [];
  searchText = '';

  newProduct: any = {
    product_name: '',
    product_price: 0,
    barcode: '',
    imgurl: ''
  };

  constructor(private api: ApiService) { }

  ngOnInit(): void {
    this.api.getProducts().subscribe(data => {
      this.products = data;
    });
  }

  get filteredProducts() {
    const q = this.searchText.trim().toLowerCase();
    if (!q) return this.products;
    return this.products.filter(p =>
      (p.product_name || '').toLowerCase().includes(q) ||
      (p.barcode || '').includes(q)
    );
  }

  addProduct() {
    this.api.addProduct(this.newProduct).subscribe(data => {
      this.products.push(data);
      this.newProduct = { product_name: '', product_price: 0, barcode: '', imgurl: '' };
    });
  }

  deleteProduct(id: number) {
    this.api.deleteProduct(id).subscribe(() => {
      this.api.getProducts().subscribe((data: Product[]) => {
        this.products = data;
      });
    });
  }

}