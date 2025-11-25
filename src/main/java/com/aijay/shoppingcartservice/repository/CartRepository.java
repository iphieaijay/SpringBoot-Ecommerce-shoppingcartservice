package com.aijay.shoppingcartservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aijay.shoppingcartservice.models.Cart;



@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
	
}