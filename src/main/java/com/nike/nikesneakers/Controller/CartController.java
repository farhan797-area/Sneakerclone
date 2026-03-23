package com.nike.nikesneakers.Controller;


import com.nike.nikesneakers.dto.CartItemRequest;
import com.nike.nikesneakers.dto.CartResponse;
import com.nike.nikesneakers.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<CartResponse> getCart(Authentication auth) {
        return ResponseEntity.ok(cartService.getCart(auth.getName()));
    }

    @PostMapping("/add")
    public ResponseEntity<CartResponse> addToCart(Authentication auth,
                                                  @Valid @RequestBody CartItemRequest request) {
        return ResponseEntity.ok(cartService.addToCart(auth.getName(), request));
    }

    @PutMapping("/update/{itemId}")
    public ResponseEntity<CartResponse> updateCartItem(Authentication auth,
                                                       @PathVariable Long itemId,
                                                       @RequestParam Integer quantity) {
        return ResponseEntity.ok(cartService.updateCartItem(auth.getName(), itemId, quantity));
    }

    @DeleteMapping("/remove/{itemId}")
    public ResponseEntity<CartResponse> removeFromCart(Authentication auth, @PathVariable Long itemId) {
        return ResponseEntity.ok(cartService.removeFromCart(auth.getName(), itemId));
    }
}
