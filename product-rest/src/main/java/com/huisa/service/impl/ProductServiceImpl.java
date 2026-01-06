package com.huisa.service.impl;

import com.huisa.dto.ProductRequest;
import com.huisa.dto.ProductResponse;
import com.huisa.exception.ResourceNotFound;
import com.huisa.model.Product;
import com.huisa.repository.ProductRepository;
import com.huisa.service.ProductService;
import com.huisa.util.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

     private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    
    @Override
    public List<ProductResponse> getProducts() {
        return productMapper.toDtoList(productRepository.findAll());
    }

    @Override
    public ProductResponse getProductById(Long id) {
        return productMapper.toDto(productRepository.findById(id).orElseThrow(
                () -> new ResourceNotFound("Product not found with id: " + id)
        ));
    }

    @Override
    public ProductResponse createProduct(ProductRequest productRequest) {
        return productMapper.toDto(productRepository.save(productMapper.toEntity(productRequest)));
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest productRequest) {
        Product productFound = productRepository.findById(id).orElseThrow(
                () -> new ResourceNotFound("Product not found with id: " + id)
        );
        productFound.setName(productRequest.name());
        productFound.setDescription(productRequest.description());
        productFound.setPrice(productRequest.price());
        productFound.setActive(productRequest.active());
        return productMapper.toDto(productRepository.save(productFound));
    }

    @Override
    public void deleteProduct(Long id) {
        Product productFound = productRepository.findById(id).orElseThrow(
                () -> new ResourceNotFound("Product not found with id: " + id)
        );
        productRepository.delete(productFound);
    }

}
