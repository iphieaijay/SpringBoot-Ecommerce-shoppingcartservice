package com.aijay.shoppingcartservice.dto;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Product {

	@Id
    private Long id;
    private String name;
    private String brandName;
    private BigDecimal price;
    private int inventory;
    private String description;

    private Long categoryId;
    private String categoryName;

    private List<String> imageUrls;
}