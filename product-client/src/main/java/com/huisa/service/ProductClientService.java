package com.huisa.service;

import com.huisa.dto.ProductClientRequest;
import com.huisa.dto.ProductClientResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductClientService {

        private final RestClient productRestClient;

    public List<ProductClientResponse> getAll() {
        return productRestClient.get()
                .retrieve()
                .body(new ParameterizedTypeReference<List<ProductClientResponse>>() {});
    }

    public ProductClientResponse getById(Long id) {
        return productRestClient.get()
                .uri("/{id}", id)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        (req, res) -> {
                            throw new RuntimeException("Producto no encontrado");
                        })
                .body(ProductClientResponse.class);
    }

    public ProductClientResponse create(ProductClientRequest request) {
        return productRestClient.post()
                .body(request)
                .retrieve()
                .body(ProductClientResponse.class);
    }
    
}
