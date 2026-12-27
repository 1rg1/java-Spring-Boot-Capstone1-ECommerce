package com.example.demo.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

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
}
