import { Component, OnInit } from '@angular/core';
import { ApiService } from '../services/api.service';
import { Order, OrderDetails, OrderItem } from '../models/order';

interface OrderLine {
  productName: string;
  price: number;
  quantity: number;
  lineTotal: number;
}

@Component({
  selector: 'app-orders',
  templateUrl: './orders.component.html',
  styleUrls: ['./orders.component.css']
})
export class OrdersComponent implements OnInit {

  orders: Order[] = [];
  selected: OrderDetails | null = null;
  selectedId: number | null = null;
  lines: OrderLine[] = [];
  loadingOrders = false;
  loadingDetails = false;
  errorMessage = '';

  constructor(private api: ApiService) { }

  ngOnInit(): void {
    this.loadOrders();
  }

  loadOrders(): void {
    this.loadingOrders = true;
    this.errorMessage = '';

    this.api.getAllOrders().subscribe({
      next: (data: Order[]) => {
        this.orders = data;
        this.loadingOrders = false;
      },
      error: () => {
        this.errorMessage = 'Could not load orders. Make sure the backend is running.';
        this.loadingOrders = false;
      }
    });
  }

  trackByOrder(index: number, order: Order): number {
    return order.order_id;
  }

  selectOrder(orderId: number): void {
    this.selectedId = orderId;
    this.loadingDetails = true;
    this.errorMessage = '';

    this.api.getOrderById(orderId).subscribe({
      next: (data: OrderDetails) => {
        this.selected = data;
        this.lines = this.groupItems(data.items);
        this.loadingDetails = false;
      },
      error: () => {
        this.errorMessage = 'Could not load the order details.';
        this.loadingDetails = false;
      }
    });
  }

  private groupItems(items: OrderItem[]): OrderLine[] {
    const map = new Map<string, OrderLine>();

    for (const item of items) {
      const existing = map.get(item.productName);
      if (existing) {
        existing.quantity += 1;
        existing.lineTotal = existing.price * existing.quantity;
      } else {
        map.set(item.productName, {
          productName: item.productName,
          price: item.price,
          quantity: 1,
          lineTotal: item.price
        });
      }
    }

    return Array.from(map.values());
  }
}