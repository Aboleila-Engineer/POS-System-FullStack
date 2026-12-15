package com.saad.pos.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Table(name = "salse")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SalseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer salse_id;

    private Integer product_id;
    private Integer order_id;

    @CreationTimestamp
    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime created_date;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", insertable = false, updatable = false)
    @JsonBackReference("product")
    private ProductEntity product;




    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", insertable = false, updatable = false)
    @JsonBackReference("order")
    private OrderEntity order;













}
