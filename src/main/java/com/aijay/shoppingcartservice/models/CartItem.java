package com.aijay.shoppingcartservice.models;

import java.math.BigDecimal;

import com.aijay.shoppingcartservice.dto.Product;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "productId")
    private Product product;

    private int quantity;
    private BigDecimal amount;
    private BigDecimal totalAmount;

    @ManyToOne
    @JoinColumn(name = "cartId")
    private Cart cart;
}
