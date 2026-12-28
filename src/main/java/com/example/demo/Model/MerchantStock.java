package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class MerchantStock {

    @NotBlank(message = "ID must not be empty")
    private String id;
    @NotBlank (message = "Productid must not be empty")
    private String productid;
    @NotBlank(message = "Merchantid must not be empty")
    private String merchantid;
    @NotNull(message = "Stock must not be empty")//And > 10 at start.
    private int stock;

    @FutureOrPresent (message = "Expiry date must be future or present")
    private LocalDate expiryDate;
    @PositiveOrZero (message = "Offer-price must be positive or zero")
    private double offerPrice = 0;

    @NotNull (message = "Delivery days must not be empty")
    @PositiveOrZero (message = "Invalid delivery days")
    private Integer deliveryDays;


}
