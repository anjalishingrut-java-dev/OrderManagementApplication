package com.example.order.dto;

import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class CartRequestDto {

    private Long userId;

    private Long productId;

    @Min(1)
    private Integer quantity;
}
