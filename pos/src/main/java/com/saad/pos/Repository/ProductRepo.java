package com.saad.pos.Repository;

import com.saad.pos.Entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<ProductEntity , Integer> {


    ProductEntity findByBarcode(String barcode);

}
