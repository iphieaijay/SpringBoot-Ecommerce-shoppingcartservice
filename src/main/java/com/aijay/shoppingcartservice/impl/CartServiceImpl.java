package com.aijay.shoppingcartservice.impl;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;

import com.aijay.shoppingcartservice.exception.ResourceNotFoundException;
import com.aijay.shoppingcartservice.models.Cart;
import com.aijay.shoppingcartservice.repository.CartItemRepository;
import com.aijay.shoppingcartservice.repository.CartRepository;
import com.aijay.shoppingcartservice.service.ICartService;
import org.springframework.stereotype.Service;


@Service
public class CartServiceImpl implements ICartService {
	
	@Autowired
	private CartRepository cartRepository;
	
	@Autowired
	private CartItemRepository cartItemRepository;
	
	@Override
	public Cart getCart(Long id) {
		 Cart cart= cartRepository.findById(id)
				 .orElseThrow(() -> new ResourceNotFoundException("Cart not found."));
		 BigDecimal totalAmount = cart.getTotalAmount();
		 cart.setTotalAmount(totalAmount);
		 
		 return cartRepository.save(cart);
		 
	}

	@Override
	public void clearCart(Long id) {
		Cart cart= getCart(id);
		cartItemRepository.deleteAllByCartId(cart.getId());
		cart.getCartItem().clear();
		cartRepository.deleteById(cart.getId());
	}

	@Override
	public BigDecimal getTotalPrice(Long id) {
		Cart cart=getCart(id);
		return cart.getTotalAmount();
	}
	
}