package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.MerchantStock;
import com.example.demo.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;
    @GetMapping("/get")
    public ResponseEntity<?> getAllMerchantStocks(){
        return ResponseEntity.status(200).body(merchantStockService.getAllMerchantStocks());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@RequestBody @Valid MerchantStock merchantStock, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        String message = merchantStockService.addMerchantStock(merchantStock);
        if(!message.equals("Merchant-Stock added successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));
        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id , @RequestBody@Valid MerchantStock merchantStock){
        String message = merchantStockService.updateMerchantStock(id,merchantStock);
        if(!message.equals("Merchant-Stock updated successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id){
        String message = merchantStockService.deleteMerchantStock(id);
        if(!message.equals("Merchant-Stock deleted successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @PutMapping("/add-stock/{merchantId}/{productId}")
    public ResponseEntity<?> addStock(@PathVariable String merchantId,
                                      @PathVariable String productId ,
                                      @RequestBody int amount){
        String message = merchantStockService.addStock(merchantId, productId , amount);
        if(!message.equals("Restocked successfully"))
            return ResponseEntity.status(400).body(new ApiResponse(message));
        return ResponseEntity.status(200).body(new ApiResponse(message));

    }

    @PutMapping("/discount/{merchantId}")
    public ResponseEntity<?> applyExpiryDiscounts(@PathVariable String merchantId) {
        int count = merchantStockService.applyExpiryDiscounts(merchantId);
        if(count == -1)
            return ResponseEntity.status(200).body(new ApiResponse("No stock records found for this merchant"));
        if(count == 0)
            return ResponseEntity.status(200).body(new ApiResponse("No offer prices changed"));
        return ResponseEntity.status(200).body(new ApiResponse("Updated stock records: " + count));
    }

    @GetMapping("/deadline/{days}")
    public ResponseEntity<?> shopByDeadline(@PathVariable int days) {
        if (days < 0)
            return ResponseEntity.status(400)
                    .body(new ApiResponse("Invalid number of days"));

        return ResponseEntity.status(200)
                .body(merchantStockService.shopByDeadline(days));
    }





}
