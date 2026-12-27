package com.example.demo.Controller;

import com.example.demo.Model.MerchantStock;
import com.example.demo.Model.Product;
import com.example.demo.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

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
            return ResponseEntity.status(400).body(message);
        return ResponseEntity.status(200).body(message);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id , @RequestBody@Valid MerchantStock merchantStock){
        String message = merchantStockService.updateMerchantStock(id,merchantStock);
        if(!message.equals("Merchant-Stock updated successfully"))
            return ResponseEntity.status(400).body(message);

        return ResponseEntity.status(200).body(message);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id){
        String message = merchantStockService.deleteMerchantStock(id);
        if(!message.equals("Merchant-Stock deleted successfully"))
            return ResponseEntity.status(400).body(message);

        return ResponseEntity.status(200).body(message);
    }

    @PutMapping("/add-stock/{merchantId}/{productId}")
    public ResponseEntity<?> addStock(@PathVariable String merchantId,@PathVariable String productId ,@RequestBody int amount){
        String message = merchantStockService.addStock(merchantId, productId , amount);
        if(!message.equals("Restocked successfully"))
            return ResponseEntity.status(400).body(message);
        return ResponseEntity.status(200).body(message);

    }






}
