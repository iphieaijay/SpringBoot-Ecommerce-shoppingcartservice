package com.aijay.shoppingcartservice.impl;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aijay.shoppingcartservice.dto.ApiResponse;
import com.aijay.shoppingcartservice.dto.Product;
import com.aijay.shoppingcartservice.exception.ResourceNotFoundException;
import com.aijay.shoppingcartservice.models.Cart;
import com.aijay.shoppingcartservice.models.CartItem;
import com.aijay.shoppingcartservice.repository.CartItemRepository;
import com.aijay.shoppingcartservice.repository.CartRepository;
import com.aijay.shoppingcartservice.service.ICartItemService;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class CartItemServiceImpl implements ICartItemService {

	@Autowired
    private CartRepository cartRepository;
    @Autowired
    private ProductClient productClient;
    @Autowired
    private  CartItemRepository cartItemRepository;

  

    @Override
    public void addItemToCart(Long cartId, Long productId, int quantity) {

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        ApiResponse productResponse = productClient.getProductById(productId);
        
        // Extract raw "data"
        Object raw = productResponse.getData();

        ObjectMapper mapper = new ObjectMapper();

        // Convert into Product
        Product product = mapper.convertValue(raw, Product.class);
        
        
        CartItem existing = cartItemRepository.findByCartIdAndProductId(cartId, productId);

        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + quantity);
            existing.setTotalAmount(
                    existing.getAmount().multiply(BigDecimal.valueOf(existing.getQuantity()))
            );
            cartItemRepository.save(existing);
            updateCartTotal(cart);
            return;
        }

        // Create new CartItem
        CartItem item = new CartItem();
        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity(quantity);
        item.setAmount(product.getPrice()); // assumes getPrice() exists
        item.setTotalAmount(product.getPrice().multiply(BigDecimal.valueOf(quantity)));

        cartItemRepository.save(item);
        updateCartTotal(cart);
    }

    @Override
    public void removeItemFromCart(Long cartId, Long productId) {

        CartItem item = cartItemRepository.findByCartIdAndProductId(cartId, productId);

        if (item == null) {
            throw new RuntimeException("Item not found in cart");
        }

        cartItemRepository.delete(item);

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        updateCartTotal(cart);
    }

    @Override
    public void updateItemQuantity(Long cartId, Long productId, int quantity) {

        CartItem item = cartItemRepository.findByCartIdAndProductId(cartId, productId);

        if (item == null) {
            throw new ResourceNotFoundException("Item not found in cart");
        }

        if (quantity <= 0) {
            cartItemRepository.delete(item);
        } else {
            item.setQuantity(quantity);
            item.setTotalAmount(
                    item.getAmount().multiply(BigDecimal.valueOf(quantity))
            );
            cartItemRepository.save(item);
        }

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        updateCartTotal(cart);
    }

    private void updateCartTotal(Cart cart) {
        BigDecimal total = cart.getCartItem().stream()
                .map(CartItem::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        cart.setTotalAmount(total);
        cartRepository.save(cart);
    }
}
