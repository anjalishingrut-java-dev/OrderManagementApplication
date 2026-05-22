package com.example.order.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductRequestDto {

    @NotBlank
    private String name;

    @Min(1)
    private Double price;

    //Quantity negative not allow
    @Min(0)
    private Integer quantity;
}
