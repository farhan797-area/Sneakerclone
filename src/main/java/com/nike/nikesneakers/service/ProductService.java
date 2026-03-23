package com.nike.nikesneakers.service;

import com.nike.nikesneakers.Repository.CategoryRepository;
import com.nike.nikesneakers.Repository.ProductRepository;
import com.nike.nikesneakers.dto.ProductRequest;
import com.nike.nikesneakers.dto.ProductResponse;
import com.nike.nikesneakers.entity.Category;
import com.nike.nikesneakers.entity.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public Page<ProductResponse> getProducts(String search, Long categoryId,
                                             BigDecimal minPrice, BigDecimal maxPrice,
                                             int page, int size, String sortBy) {
        Sort sort = Sort.by(sortBy.equals("price_asc") ? Sort.Direction.ASC : Sort.Direction.DESC,
                sortBy.contains("price") ? "price" : "createdAt");
        Pageable pageable = PageRequest.of(page, size, sort);

        return productRepository.findWithFilters(search, categoryId, minPrice, maxPrice, pageable)
                .map(this::toResponse);
    }

    public ProductResponse getProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return toResponse(product);
    }

    public ProductResponse createProduct(ProductRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .category(category)
                .imageUrl(request.getImageUrl())
                .sizes(request.getSizes())
                .colors(request.getColors())
                .stock(request.getStock() != null ? request.getStock() : 0)
                .build();

        return toResponse(productRepository.save(product));
    }

    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setCategory(category);
        product.setImageUrl(request.getImageUrl());
        product.setSizes(request.getSizes());
        product.setColors(request.getColors());
        if (request.getStock() != null) product.setStock(request.getStock());

        return toResponse(productRepository.save(product));
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    private ProductResponse toResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .categoryName(product.getCategory() != null ? product.getCategory().getName() : null)
                .categoryId(product.getCategory() != null ? product.getCategory().getId() : null)
                .imageUrl(product.getImageUrl())
                .sizes(product.getSizes())
                .colors(product.getColors())
                .stock(product.getStock())
                .createdAt(product.getCreatedAt())
                .build();
    }
}
