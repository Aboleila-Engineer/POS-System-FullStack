package com.saad.pos.Entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Table(name = "products")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer product_id;

    private String product_name;

    private Double product_price;

    private String barcode;

    private String imgurl;

    public void setproduct_id(Integer productId) {
        this.product_id = productId;
    }


    @JsonManagedReference("product")
    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    private List<SalseEntity> salse;


}
