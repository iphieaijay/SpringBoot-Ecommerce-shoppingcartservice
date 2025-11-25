package com.aijay.shoppingcartservice.controller;

import com.aijay.shoppingcartservice.dto.ApiResponse;
import com.aijay.shoppingcartservice.exception.ResourceNotFoundException;
import com.aijay.shoppingcartservice.models.Cart;
import com.aijay.shoppingcartservice.service.ICartService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

import static org.springframework.http.HttpStatus.NOT_FOUND;


/**
 * REST Controller for managing shopping cart operations.
 * Provides endpoints for retrieving, clearing, and calculating cart totals.
 */
@Tag(name = "Cart", description = "Shopping Cart Management API")
@RestController
@RequestMapping("/api/v1/carts")
@RequiredArgsConstructor
public class CartController {

	@Autowired
    private ICartService cartService;

	/**
     * Retrieves a cart by its ID.
     *
     * @param cartId the cart identifier
     * @return ResponseEntity containing the cart data or error message
     */
    @Operation(
            summary = "Get cart by ID",
            description = "Retrieves a shopping cart with all its items and details"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Cart found successfully",
                    content = @Content(schema = @Schema(implementation = ApiResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Cart not found",
                    content = @Content(schema = @Schema(implementation = ApiResponse.class))
            )
    })
    @GetMapping("/{cartId}")
    public ResponseEntity<ApiResponse> getCart(@PathVariable Long cartId) {
        try {
            Cart cart = cartService.getCart(cartId);
            return ResponseEntity.ok(new ApiResponse("success", "Cart returned successfully", cart));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse("failed", "Cart not found", null));
        }
    }

    /**
     * Clears all items from a cart.
     *
     * @param cartId the cart identifier
     * @return ResponseEntity with success or error message
     */
    @Operation(
            summary = "Clear cart",
            description = "Removes all items from the shopping cart"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Cart cleared successfully",
                    content = @Content(schema = @Schema(implementation = ApiResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Cart not found",
                    content = @Content(schema = @Schema(implementation = ApiResponse.class))
            )
    })
    @DeleteMapping("/{cartId}/clear")
    public ResponseEntity<ApiResponse> clearCart(@PathVariable Long cartId) {
        try {
            cartService.clearCart(cartId);
            return ResponseEntity.ok(new ApiResponse("success", "Cart cleared successfully", null)            );
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND)
                    .body(new ApiResponse("failed", "Cart not found", null));
        }
    }

    /**
     * Retrieves the total price of all items in a cart.
     *
     * @param cartId the cart identifier
     * @return ResponseEntity containing the total price or error message
     */
    @Operation(
            summary = "Get cart total price",
            description = "Calculates and returns the total price of all items in the cart"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Total price calculated successfully",
                    content = @Content(schema = @Schema(implementation = ApiResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Cart not found",
                    content = @Content(schema = @Schema(implementation = ApiResponse.class))
            )
    })
    @GetMapping("/{cartId}/total-price")
    public ResponseEntity<ApiResponse> getTotalPrice(@PathVariable Long cartId) {
        try {
            BigDecimal totalPrice = cartService.getTotalPrice(cartId);
            return ResponseEntity.ok(
                    new ApiResponse("success", "Total price retrieved", totalPrice)
            );
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND)
                    .body(new ApiResponse("failed", "Cart not found", null));
        }
    }
}
