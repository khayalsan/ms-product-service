package com.example.msproductservice.controller;

import com.example.msproductservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)

    public void deleteProduct(@PathVariable Long id,@RequestHeader("user-id") Long userId) {
        System.out.println("user-id: " + userId);
        productService.deleteById(id, userId);
    }

}
