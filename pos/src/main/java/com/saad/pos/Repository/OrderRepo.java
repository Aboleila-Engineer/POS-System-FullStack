package com.saad.pos.Repository;

import com.saad.pos.Entity.OrderEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<OrderEntity ,Integer> {


}
