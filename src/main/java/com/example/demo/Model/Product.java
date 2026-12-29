package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;

@Data
@AllArgsConstructor
public class Product {
    @NotBlank (message = "ID must not be empty")
    private String id;
    @NotBlank (message = "Name must not be empty")
    @Size(min= 4 , message = "The name must be more than 3 characters")
    private String name;
    @NotNull (message = "Price must not be empty")
    @Positive (message = "Price should be positive")
    private double price;
    @NotBlank (message = "Category ID must not be empty")
    private String categoryId;

    private ArrayList<String> allergens = new ArrayList<>();
    @PositiveOrZero(message = "Previous-price should be positive or zero")
    private double previousPrice;
    @PositiveOrZero (message = "Lowest-Price-Last-30-Days should be positive or zero")
    private double lowestPriceLast30Days;

    private ArrayList<String> compatibleProductIds = new ArrayList<>();
}
