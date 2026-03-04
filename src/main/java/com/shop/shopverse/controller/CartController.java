package com.shop.shopverse.controller;

import com.shop.shopverse.entity.*;
import com.shop.shopverse.repository.*;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;

    public CartController(CartRepository cartRepository,
                          ProductRepository productRepository,
                          CartItemRepository cartItemRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.cartItemRepository = cartItemRepository;
    }

    // 1️⃣ Create Cart
    @PostMapping
    public Cart createCart() {
        Cart cart = new Cart();
        cart.setTotalAmount(0);
        return cartRepository.save(cart);
    }

    // 2️⃣ Add Product to Cart
    @PostMapping("/{cartId}/add/{productId}")
    public Cart addProductToCart(@PathVariable Long cartId,
                                 @PathVariable Long productId,
                                 @RequestParam int quantity) {

        Cart cart = cartRepository.findById(cartId).orElseThrow();
        Product product = productRepository.findById(productId).orElseThrow();

        CartItem cartItem = new CartItem();
        cartItem.setProduct(product);
        cartItem.setQuantity(quantity);
        cartItem.setCart(cart);

        cartItemRepository.save(cartItem);

        // Update total amount
        double total = cart.getTotalAmount() + (product.getPrice() * quantity);
        cart.setTotalAmount(total);

        return cartRepository.save(cart);
    }

    // 3️⃣ View Cart
    @GetMapping("/{cartId}")
    public Cart viewCart(@PathVariable Long cartId) {
        return cartRepository.findById(cartId).orElseThrow();
    }
}