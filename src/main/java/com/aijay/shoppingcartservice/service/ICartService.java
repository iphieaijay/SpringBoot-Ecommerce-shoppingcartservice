package com.aijay.shoppingcartservice.service;

import java.math.BigDecimal;
import com.aijay.shoppingcartservice.models.Cart;

public interface ICartService {
	Cart getCart(Long id);
	void clearCart(Long id);
	BigDecimal getTotalPrice(Long id);
}