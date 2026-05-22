package com.example.order.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Many order items belong to one order
    @ManyToOne
    private Orders orders;

    //Many order items can refer same product
    @ManyToOne
    private Product product;

    private Integer quantity;

    private Double price;
}
