
import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Product } from '../models/product';
import { Order, OrderDetails } from '../models/order';

@Injectable({
  providedIn: 'root'
})
export class ApiService {
  private baseUrl = 'http://localhost:8080';

  constructor(private http: HttpClient) {}

  getProducts(): Observable<Product[]> {
    return this.http.get<Product[]>(this.baseUrl + '/products/allproducts');
  }

  addProduct(product: Product): Observable<Product> {
    return this.http.post<Product>(this.baseUrl + '/products/adduser', product);
  }

  deleteProduct(id: number) {
    return this.http.delete(this.baseUrl + '/products/deleteproduct/' + id);
  }

  login(username: string, password: string): Observable<string> {
    return this.http.post(
      this.baseUrl + '/api/auth/login',
      { username, password },
      { responseType: 'text' }
    );
  }

  saveOrder(items: { product_id: number; productprice: number }[]): Observable<Order> {
    const token = sessionStorage.getItem('token');
    const headers = token
      ? new HttpHeaders({ Authorization: 'Bearer ' + token })
      : new HttpHeaders();

    return this.http.post<Order>(this.baseUrl + '/orders/saveorder', items, { headers });
  }

  getAllOrders(): Observable<Order[]> {
    return this.http.get<Order[]>(this.baseUrl + '/orders/getallorders');
  }

  getOrderById(orderId: number): Observable<OrderDetails> {
    return this.http.get<OrderDetails>(
      this.baseUrl + '/orders/getordersbyid?order_id=' + orderId
    );
  }
}
