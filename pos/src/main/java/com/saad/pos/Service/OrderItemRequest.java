package com.saad.pos.Service;


import lombok.Data;

@Data
public class OrderItemRequest {
  private Integer product_id;
    private Double productprice;

}
