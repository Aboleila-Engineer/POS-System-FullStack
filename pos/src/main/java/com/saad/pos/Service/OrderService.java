package com.saad.pos.Service;

import com.saad.pos.DTO.OrderResponse;
import com.saad.pos.Entity.OrderEntity;
import com.saad.pos.Entity.ProductEntity;
import com.saad.pos.Entity.SalseEntity;
import com.saad.pos.Repository.OrderRepo;
import com.saad.pos.Repository.ProductRepo;
import com.saad.pos.Repository.SalseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private SalseRepo salseRepo;

    @Autowired
    private ProductRepo productRepo;






    public OrderEntity saveorder(List<OrderItemRequest> order) {
        double total = 0.0;

        if (order != null) {
            for (OrderItemRequest item : order) {
                if (item.getProductprice() != null) {
                    total += item.getProductprice();
                }
            }
        }

        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setTotal(total);

        return this.orderRepo.save(orderEntity);
    }


    public List<OrderEntity>getallorders(){
        return  this.orderRepo.findAll();
    }



    public OrderResponse getorderbyid(Integer order_id) {
        OrderEntity order = this.orderRepo.findById(order_id)
                .orElseThrow(() -> new RuntimeException("Order not found: " + order_id));

        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getOrder_id());
        response.setTotal(order.getTotal());
        response.setItems(this.salseRepo.findItemsByOrder(order_id));
        return response;
    }




}