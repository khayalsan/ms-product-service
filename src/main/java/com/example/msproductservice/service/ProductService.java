package com.example.msproductservice.service;

import com.example.msproductservice.client.PermissionClient;
import com.example.msproductservice.entity.ProductEntity;
import com.example.msproductservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final PermissionClient permissionClient;

    public ProductEntity findById(Long id) {
        return productRepository.findById(id).orElseThrow();
    }

    public void deleteById(Long id, Long userId) {
        if (!permissionClient.hasPermission(userId, "product", "DELETE")) {
            throw new RuntimeException("Access denied");
        }
        var productEntity = productRepository.findById(id).orElseThrow();

        productEntity.setIsActive(false);
        productRepository.save(productEntity);
    }

}
