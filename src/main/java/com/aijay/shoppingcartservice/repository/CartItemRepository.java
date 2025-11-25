package com.aijay.shoppingcartservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aijay.shoppingcartservice.models.CartItem;



@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

	void deleteAllByCartId(Long id);

	CartItem findByCartIdAndProductId(Long cartId, Long productId);
	
}