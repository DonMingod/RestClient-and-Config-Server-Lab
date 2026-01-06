package com.huisa.dto;

import lombok.Builder;

@Builder
public record ProductClientResponse(
        Long id,
        String name,
        String description,
        Double price,
        Boolean active
) {
}