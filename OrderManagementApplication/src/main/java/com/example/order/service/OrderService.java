package com.example.order.service;

import com.example.order.entity.*;
import com.example.order.exception.InsufficientInventoryException;
import com.example.order.exception.ResourceNotFoundException;
import com.example.order.repository.CartRepository;
import com.example.order.repository.OrderRepository;
import com.example.order.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    CartRepository cartRepository;

    @Autowired
    ProductRepository productRepository;

    @Autowired
    OrderRepository orderRepository;


    @Transactional
    public String placeOrder(Long userId) {

        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cart not found"));

        Orders orders = new Orders();
        orders.setUser(cart.getUser());
        orders.setOrderDate(LocalDateTime.now());

        List<OrderItem> orderItems = new ArrayList<>();

        double total = 0;

        for (CartItem cartItem : cart.getCartItems()) {

            Product product = cartItem.getProduct();

            if (product.getQuantity() < cartItem.getQuantity()) {
                throw new InsufficientInventoryException(
                        "Insufficient inventory for " + product.getName());
            }

            product.setQuantity(
                    product.getQuantity() - cartItem.getQuantity());

            productRepository.save(product);

            OrderItem item = new OrderItem();

            item.setOrders(orders);
            item.setProduct(product);
            item.setQuantity(cartItem.getQuantity());
            item.setPrice(product.getPrice());

            total += product.getPrice() * cartItem.getQuantity();

            orderItems.add(item);
        }

        orders.setTotalAmount(total);
        orders.setOrderItems(orderItems);

        orderRepository.save(orders);

        cart.getCartItems().clear();
        cartRepository.save(cart);

        return "Order placed successfully";
    }
}
