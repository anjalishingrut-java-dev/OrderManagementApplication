package com.example.order.service;

import com.example.order.dto.CartRequestDto;
import com.example.order.entity.Cart;
import com.example.order.entity.CartItem;
import com.example.order.entity.Product;
import com.example.order.entity.User;
import com.example.order.exception.ResourceNotFoundException;
import com.example.order.repository.CartItemRepository;
import com.example.order.repository.CartRepository;
import com.example.order.repository.ProductRepository;
import com.example.order.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CartService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    ProductRepository productRepository;

    @Autowired
    CartRepository cartRepository;

    @Autowired
    CartItemRepository cartItemRepository;

    public String addToCart(CartRequestDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        Cart cart = cartRepository.findByUserId(user.getId())
                .orElse(null);

        if(cart == null){

            cart = new Cart();
            cart.setUser(user);
            cart.setCartItems(new ArrayList<>());

            cartRepository.save(cart);
        }

        CartItem cartItem = new CartItem();

        cartItem.setCart(cart);
        cartItem.setProduct(product);
        cartItem.setQuantity(dto.getQuantity());

        cartItemRepository.save(cartItem);

        return "Product added to cart";
    }


    public String removeCartItem(Long cartItemId) {

        cartItemRepository.deleteById(cartItemId);

        return "Cart item removed";
    }


    public String updateCartItem(Long cartItemId,
                                 Integer quantity) {

        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cart item not found"));

        cartItem.setQuantity(quantity);

        cartItemRepository.save(cartItem);

        return "Cart updated successfully";
    }


    public List<CartItem> getCartByUser(Long userId){

        Cart cart =
                cartRepository.findByUserId(userId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Cart Not Found"));

        return cart.getCartItems();
    }
}
