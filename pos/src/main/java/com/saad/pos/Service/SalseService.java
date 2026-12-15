package com.saad.pos.Service;

import com.saad.pos.Entity.OrderEntity;
import com.saad.pos.Entity.SalseEntity;
import com.saad.pos.Repository.SalseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class SalseService {

    @Autowired
    private SalseRepo salseRepo;

    @Autowired
    private OrderService orderService;

    @Transactional
    public OrderEntity salseSalse(List<OrderItemRequest> order) {
        if (order == null || order.isEmpty()) {
            return null;
        }

        OrderEntity ord = this.orderService.saveorder(order);
        List<SalseEntity> salseList = new ArrayList<>();

        for (OrderItemRequest item : order) {
            SalseEntity salse = new SalseEntity();
            salse.setOrder_id(ord.getOrder_id());
            salse.setProduct_id(item.getProduct_id());
            salseList.add(salse);
        }

        this.salseRepo.saveAll(salseList);
        return ord;
    }



    public List<SalseEntity> getallSalse(){
        return salseRepo.findAll();
    }












}