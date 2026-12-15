
export interface Order {
  order_id: number;
  total: number;
}

export interface OrderItem {
  productName: string;
  price: number;
}

export interface OrderDetails {
  orderId: number;
  total: number;
  items: OrderItem[];
}




























