package com.example.demo.Service;

import com.example.demo.Model.Merchant;
import com.example.demo.Model.MerchantStock;
import com.example.demo.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class MerchantStockService {

    private final ProductService productService;
    private final MerchantService merchantService;
    ArrayList<MerchantStock> merchantStocks = new ArrayList<>();
    //1. Get
    public ArrayList<MerchantStock> getAllMerchantStocks(){
        return merchantStocks;
    }

    //2. Add
    public String addMerchantStock(MerchantStock merchantStock) {
        for (int i = 0; i < merchantStocks.size(); i++) {
            if (merchantStocks.get(i).getId().equals(merchantStock.getId())) {
                return "Merchant-Stock ID already exist";
            }
        if (merchantStocks.get(i).getProductid().equals(merchantStock.getProductid())
        && merchantStocks.get(i).getMerchantid().equals(merchantStock.getMerchantid()))
            return "Product already exists in this merchant stock";
    }
        if(merchantStock.getStock() > 10) {
            for (Product p : productService.products)
                if (p.getId().equals(merchantStock.getProductid()))
                    for (Merchant m : merchantService.merchants) {
                        if (m.getId().equals(merchantStock.getMerchantid())) {
                            merchantStocks.add(merchantStock);
                            return "Merchant-Stock added successfully";
                        }
                    }
            return "Invalid Product or Merchant ID";
        }
        return "Stock must be more than 10 initially";
    }

    //3. Update
    public String updateMerchantStock(String id , MerchantStock merchantStock) {
        if(!id.equals(merchantStock.getId()))
            return "ID cannot be changed";
        for (int i = 0; i < merchantStocks.size(); i++)
            if (id.equals(merchantStocks.get(i).getId())) {
                if (merchantStock.getStock() >= 0){
                    for (Product p : productService.products)
                        if (p.getId().equals(merchantStock.getProductid()))
                            for (Merchant m : merchantService.merchants) {
                                if (m.getId().equals(merchantStock.getMerchantid())) {

                                    merchantStocks.set(i, merchantStock);
                                    return "Merchant-Stock updated successfully";
                                }
                            }
                    return "Invalid Product or Merchant ID";
                }
                return "Invalid stock";
            }
        return "MerchantStock ID not found";
    }
    //4. Delete
    public String deleteMerchantStock(String id ){
        for(MerchantStock m : merchantStocks)
            if(m.getId().equals(id)){
                merchantStocks.remove(m);
                return "MerchantStock deleted successfully";
            }
        return "MerchantStock ID not found";
    }

    //5. Merchant add products
    public String addStock(String merchantId, String productId, int amount){
      boolean found= false;
        for(Merchant m: merchantService.merchants)
            if(merchantId.equals(m.getId())){
                found= true;
                break;
            }
        if(!found)
            return "Merchant ID not found";

        found= false;
        for (Product p : productService.products)
            if (productId.equals(p.getId()))
                found= true;
        if(!found)
            return "Product ID not found";
        if(amount <= 0)
            return "Invalid amount" ;
        for(MerchantStock m:merchantStocks ) {
            if(m.getMerchantid().equals(merchantId)
                    && m.getProductid().equals(productId)) {
                m.setStock(amount + m.getStock());
                return "Restocked successfully";
            }
        }
        return "Merchant-Stock not found";
    }



}
