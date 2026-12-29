package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;

@Data
@AllArgsConstructor
public class User {
    @NotBlank(message = "ID must not be empty")
    private String id;
    @NotBlank (message = "Username must not be empty")
    @Size(min= 6 , message = "The username must be more than 5 characters")
    private String username;
    @NotBlank (message = "Password must not be empty")
    @Pattern(regexp = "[0-9a-zA-Z]{7,}" , message = "Password must be contains characters and digits and have to be more than 6 length long.")
    private String password;
    @NotBlank (message = "Email must not be empty")
    @Email (message = "Invalid email")
    private String email;
    @Pattern(regexp = "^(Admin|Customer)$")
    private String role;
    @NotNull(message = "Balance must not be empty")
    @Positive (message = "Balance have to be positive")
    private double balance;

    private ArrayList<String> allergies = new ArrayList<>();
}
