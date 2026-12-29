package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Product;
import com.example.demo.Model.User;
import com.example.demo.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers(){
        return ResponseEntity.status(200).body(userService.getAllUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUsers(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        String message = userService.addUser(user);
        if(!message.equals("User added successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));
        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id , @RequestBody@Valid User user){
        String message = userService.updateUser(id,user);
        if(!message.equals("User updated successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id){
        String message = userService.deleteUser(id);
        if(!message.equals("User deleted successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @PutMapping("/buy-product/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable String userId ,
                                        @PathVariable String productId,
                                        @PathVariable String merchantId){
        String message = userService.buyProduct(userId,productId, merchantId);
        if(!message.equals("Product purchased successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @GetMapping("/check-allergy/{userId}/{productId}")
    public ResponseEntity<?> checkAllergy(@PathVariable String userId, @PathVariable String productId) {
        String message = userService.checkAllergy(userId, productId);

        if (message.equals("User ID not found") ||
                message.equals("Product ID not found") ||
                message.equals("Allergy information is missing")) {
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }


}
