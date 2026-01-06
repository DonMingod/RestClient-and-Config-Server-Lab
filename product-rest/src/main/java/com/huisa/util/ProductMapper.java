package com.huisa.util;

import com.huisa.dto.ProductRequest;
import com.huisa.dto.ProductResponse;
import com.huisa.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "id", ignore = true)
    Product toEntity(ProductRequest productRequest);

    ProductResponse toDto(Product product);
    
    List<ProductResponse> toDtoList(List<Product> products);

}
