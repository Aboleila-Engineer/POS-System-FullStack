package com.saad.pos.DTO;

import lombok.Data;

import java.util.List;

@Data
public class OrderResponse {

    private Integer orderId;
    private Double total;
    private List<OrderItemDTO> items;

}