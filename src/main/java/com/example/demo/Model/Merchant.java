package com.example.demo.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Merchant {

    @NotBlank(message = "ID must not be empty")
    private String id;
    @NotBlank (message = "Name must not be empty")
    @Size(min= 4 , message = "The name must be more than 3 characters")
    private String name;

}
