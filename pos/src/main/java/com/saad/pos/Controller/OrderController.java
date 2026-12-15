package com.saad.pos.Controller;

import com.saad.pos.DTO.OrderResponse;
import com.saad.pos.Entity.OrderEntity;
import com.saad.pos.Service.OrderItemRequest;
import com.saad.pos.Service.OrderService;
import com.saad.pos.Service.SalseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(path = "/orders")
@RestController
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private SalseService salseService;

    @PostMapping(path = "/saveorder")
    public OrderEntity saveorder(@RequestBody List<OrderItemRequest> order) {
        return this.salseService.salseSalse(order);
    }

    @GetMapping(path = "/getallorders")
    public List<OrderEntity> getallorders() {
        return this.orderService.getallorders();
    }


    @GetMapping(path = "/getordersbyid")
    public OrderResponse getorderById(@RequestParam Integer order_id) {
        return this.orderService.getorderbyid(order_id);
    }

}