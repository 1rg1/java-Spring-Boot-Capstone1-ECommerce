package com.example.demo.Service;

import com.example.demo.Model.Category;
import com.example.demo.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final CategoryService categoryService;
    ArrayList<Product> products = new ArrayList<>();
    //1, Get
    public ArrayList<Product> getAllProducts(){
        return products;
    }

    //3. Add
    public String addProduct(Product product){

        for(Product p : products){
            if(p.getId().equals(product.getId()))
                return "Product ID already exists";
        }

      for(Category c : categoryService.categories)
        if(c.getId().equals(product.getCategoryId())) {
            products.add(product);
            return "Product added successfully";
        }
      return "Category ID not found";
    }
    //3. Update
    public String updateProduct(String id , Product product){
        if(!id.equals(product.getId()))
            return "ID cannot be changed";
        for(int i=0 ; i<products.size() ;i++)
            if(product.getId().equals(products.get(i).getId())) {

                for(Category c : categoryService.categories){
                    if(c.getId().equals(product.getCategoryId())) {
                        products.set(i,product);
                        return "Product updated successfully";
                    }
                }
                return "Category ID not found";
            }
        return "Product ID not found";
    }
    //4. Delete
    public String deleteProduct(String id ){
        for(Product p : products)
            if(p.getId().equals(id)){
                products.remove(p);
                return "Product deleted successfully";
            }
        return "Product ID not found";
    }

    //5. Check deal
    public String checkDeal(String productId) {
        for (Product p : products) {
            if (p.getId().equals(productId)) {
                if (p.getPreviousPrice() == 0 || p.getLowestPriceLast30Days() == 0)
                    return "Not enough price history to evaluate this deal";
                if (p.getPrice() >= p.getPreviousPrice())
                    return "No discount";

                if (p.getPrice() <= p.getLowestPriceLast30Days())
                    return "Great deal! Lowest price in 30 days";

                return "Discounted, but it was cheaper before";
            }
        }
        return "Product ID not found";
    }


    public String checkCompatibility(String productId , String otherId){
        Product selectedProduct = null;
        Product otherProduct = null;

        for(Product p : products) {   // Just find user products
            if (p.getId().equals(productId))
                selectedProduct = p;

            if(p.getId().equals(otherId))
                otherProduct = p;
        }
        // check if found
        if(selectedProduct == null || otherProduct == null)
            return "Product ID not found";

        // real checking
        if(selectedProduct.getCompatibleProductIds().contains(otherId))
            return "Products are compatible";

        return "Compatibility not confirmed";
    }






}
