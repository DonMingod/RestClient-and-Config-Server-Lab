package com.huisa.dto;

import lombok.Builder;

@Builder
public record ProductClientRequest(
        String name,
        String description,
        Double price,
        Boolean active
) {
}