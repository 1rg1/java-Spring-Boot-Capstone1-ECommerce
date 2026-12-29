package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Product;
import com.example.demo.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllProducts(){
        return ResponseEntity.status(200).body(productService.getAllProducts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody@Valid Product product, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        String message = productService.addProduct(product);
        if(!message.equals("Product added successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));
        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable String id , @RequestBody@Valid Product product){
        String message = productService.updateProduct(id,product);
        if(!message.equals("Product updated successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id){
        String message = productService.deleteProduct(id);
        if(!message.equals("Product deleted successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @GetMapping("/check-deal/{productId}")
    public ResponseEntity<?> checkDeal(@PathVariable String productId) {
        String message = productService.checkDeal(productId);

        if (message.equals("Product ID not found"))
            return ResponseEntity.status(400).body(new ApiResponse(message));

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @GetMapping("/check-compatibility/{productId}/{otherId}")
    public ResponseEntity<?> checkCompatibility(@PathVariable String productId,
                                                @PathVariable String otherId) {
        String message = productService.checkCompatibility(productId, otherId);

        if (message.equals("Product ID not found"))
            return ResponseEntity.status(400).body(new ApiResponse(message));

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

}
