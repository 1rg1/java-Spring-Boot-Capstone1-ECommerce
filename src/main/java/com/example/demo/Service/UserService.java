package com.example.demo.Service;

import com.example.demo.Model.Merchant;
import com.example.demo.Model.MerchantStock;
import com.example.demo.Model.Product;
import com.example.demo.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class UserService {

    private final ProductService productService;
    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;

    ArrayList<User> users = new ArrayList<>();
    //1. Get
    public ArrayList<User> getAllUsers(){
        return users;
    }

    //2. Add
    public String addUser(User user){
        for(User u : users)
            if(u.getId().equals(user.getId()))
                return "User ID already exist";
        users.add(user);
        return "User added successfully";
    }
    //3. Update
    public String updateUser(String id , User user){
        if(!id.equals(user.getId()))
            return "ID cannot be changed";
        for(int i=0 ; i<users.size() ;i++)
            if(user.getId().equals(users.get(i).getId())) {
                users.set(i, user);
                return "User updated successfully";
            }
        return "User ID not found";
    }
    //4. Delete
    public String deleteUser(String id ){
        for(User u : users)
            if(u.getId().equals(id)){
                users.remove(u);
                return "User deleted successfully";
            }
        return "User ID not found";
    }

    //5. Buy product
    public String buyProduct(String userId, String productId , String merchantId){
        Product selectedProduct = null;
        boolean found = false;
        for(Product p: productService.products)
            if(p.getId().equals(productId)){
                found = true;
                selectedProduct = p;
                break;
            }
        if(!found)
            return "Product ID not found";

        found = false;
        for(Merchant m : merchantService.merchants)
            if(m.getId().equals(merchantId)){
                found = true;
                break;
            }
        if(!found)
            return "Merchant ID not found";

        User selectedUser = null;
        found= false;
        for(User u : users)
            if(u.getId().equals(userId)) {
                found = true;
                selectedUser = u;
                break;
            }

        if(!found)
            return "User ID not found";

        for(MerchantStock m : merchantStockService.merchantStocks)
            if(m.getProductid().equals(productId)
                    && m.getMerchantid().equals(merchantId)) {
                if (m.getStock() <= 0)
                    return "Product is out of stock";

                if(m.getExpiryDate() != null && !m.getExpiryDate().isAfter(LocalDate.now())) //check expiry date
                    return "Product is expired";

                double finalPrice; //check if there is an offer

                if (m.getOfferPrice() == 0)
                     finalPrice = selectedProduct.getPrice();
                else
                    finalPrice = m.getOfferPrice();
                if (selectedUser.getBalance() < finalPrice)
                    return "Insufficient balance";
                m.setStock(m.getStock() - 1);
                selectedUser.setBalance(selectedUser.getBalance() - finalPrice);
                return "Product purchased successfully";
            }
        return "Merchant-stock not found";
    }

    public String checkAllergy(String userId , String productId){
        User selectedUser = null;
        Product selectedProduct = null;

        for(User u : users){
            if(u.getId().equals(userId)){
                selectedUser = u;
                break;
            }
        }
        if(selectedUser == null)
            return "User ID not found";
        for(Product p : productService.products) {
            if (p.getId().equals(productId)) {
                selectedProduct = p;
                break;
            }
        }
        if(selectedProduct == null)
            return "Product ID not found";

        if(selectedUser.getAllergies() == null || selectedProduct.getAllergens() == null)
            return "Allergy information is missing";

        for(String allergy : selectedUser.getAllergies())
            if(selectedProduct.getAllergens().contains(allergy))
                return "Allergy warning! ";

        return "No match with recorded allergies";
    }


}
