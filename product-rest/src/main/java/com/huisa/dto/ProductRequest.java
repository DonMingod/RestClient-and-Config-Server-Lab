package com.huisa.dto;

import lombok.Builder;

@Builder
public record ProductRequest (
    String name,
    String description,
    Double price,
    Boolean active
) {
}
