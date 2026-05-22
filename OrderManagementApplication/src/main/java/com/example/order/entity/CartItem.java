package com.example.order.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cart_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Many cart items belong to one cart
    @ManyToOne
    private Cart cart;

    //Many cart items can refer same product
    @ManyToOne
    private Product product;

    private Integer quantity;
}