package com.aijay.shoppingcartservice.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import static org.springframework.http.HttpStatus.NOT_FOUND;
import com.aijay.shoppingcartservice.dto.ApiResponse;
import com.aijay.shoppingcartservice.dto.CartItemRequest;
import com.aijay.shoppingcartservice.exception.ResourceNotFoundException;
import com.aijay.shoppingcartservice.service.ICartItemService;

/**
 * REST Controller for managing cart items.
 * Provides endpoints for adding, removing, and updating items in shopping carts.
 */
@Tag(name = "Cart Items", description = "Cart Item Management API - Operations for managing items within shopping carts")
@RestController
@RequestMapping("/api/cartitems")
@RequiredArgsConstructor
public class CartItemController {

    @Autowired
    private ICartItemService cartItemService;

    /**
     * Adds a new item to the shopping cart or increases quantity if item already exists.
     *
     * @param request CartItemRequest containing cartId, productId, and quantity
     * @return ResponseEntity with success or error message
     */
    @Operation(
            summary = "Add item to cart",
            description = "Adds a product to the specified shopping cart with the given quantity. " +
                         "If the item already exists in the cart, the quantity will be increased."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Item added to cart successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Cart or product not found",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid request body",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            )
    })
    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addItemToCart(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Cart item details including cart ID, product ID, and quantity",
                    required = true,
                    content = @Content(schema = @Schema(implementation = CartItemRequest.class))
            )
            @RequestBody CartItemRequest request) {
        try {
            cartItemService.addItemToCart(request.getCartId(), request.getProductId(), request.getQuantity());
            return ResponseEntity.ok(new ApiResponse("success", "Item added to cart successfully", null));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse("failed", "Cart not found", null));
        }
    }

    /**
     * Removes an item from the shopping cart.
     *
     * @param cartId the cart identifier
     * @param productId the product identifier to remove
     * @return ResponseEntity with success or error message
     */
    @Operation(
            summary = "Remove item from cart",
            description = "Removes a specific product from the shopping cart. The entire item will be removed regardless of quantity."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Item removed from cart successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Cart or item not found",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            )
    })
    @DeleteMapping("/remove")
    public ResponseEntity<ApiResponse> removeItemFromCart(
            @Parameter(description = "ID of the cart containing the item", required = true, example = "1")
            @RequestParam Long cartId,
            @Parameter(description = "ID of the product to remove from cart", required = true, example = "101")
            @RequestParam Long productId
    ) {
        try {
            cartItemService.removeItemFromCart(cartId, productId);
            return ResponseEntity.ok(new ApiResponse("success", "Item removed from cart successfully", null));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse("failed", "Cart not found", null));
        }
    }

    /**
     * Updates the quantity of an existing item in the cart.
     *
     * @param request CartItemRequest containing cartId, productId, and new quantity
     * @return ResponseEntity with success or error message
     */
    @Operation(
            summary = "Update item quantity",
            description = "Updates the quantity of an existing product in the shopping cart. " +
                         "Use this endpoint to increase or decrease the quantity of an item."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Item quantity updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Cart or item not found",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid quantity value",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponse.class)
                    )
            )
    })
    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateItemQuantity(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Cart item details including cart ID, product ID, and new quantity",
                    required = true,
                    content = @Content(schema = @Schema(implementation = CartItemRequest.class))
            )
            @RequestBody CartItemRequest request) {
        try {
            cartItemService.updateItemQuantity(request.getCartId(), request.getProductId(), request.getQuantity());
            return ResponseEntity.ok(new ApiResponse("success", "Item quantity updated successfully", null));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND)
                    .body(new ApiResponse("failed", "Cart not found", null));
        }
    }
}