package com.saad.pos.Repository;

import com.saad.pos.DTO.OrderItemDTO;
import com.saad.pos.Entity.SalseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SalseRepo extends JpaRepository<SalseEntity ,Integer> {

    @Query("SELECT new com.saad.pos.DTO.OrderItemDTO(p.product_name, p.product_price) " +
            "FROM SalseEntity s JOIN s.product p WHERE s.order_id = :orderId")
    List<OrderItemDTO> findItemsByOrder(@Param("orderId") Integer orderId);
}














