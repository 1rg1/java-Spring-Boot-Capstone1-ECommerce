package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Merchant;
import com.example.demo.Model.Product;
import com.example.demo.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllMerchants(){
        return ResponseEntity.status(200).body(merchantService.getAllMerchants());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@RequestBody @Valid Merchant merchant, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        String message = merchantService.addMerchant(merchant);
        if(!message.equals("Merchant added successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));
        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable String id , @RequestBody@Valid Merchant merchant){
        String message = merchantService.updateMerchant(id,merchant);
        if(!message.equals("Merchant updated successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable String id){
        String message = merchantService.deleteMerchant(id);
        if(!message.equals("Merchant deleted successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

}
