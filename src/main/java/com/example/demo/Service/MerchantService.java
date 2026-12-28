package com.example.demo.Service;

import com.example.demo.Model.Category;
import com.example.demo.Model.Merchant;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantService {

    ArrayList<Merchant> merchants = new ArrayList<>();
    //1. Get
    public ArrayList<Merchant> getAllMerchants(){
        return merchants;
    }

    //2. Add
    public String addMerchant(Merchant merchant){
        for(Merchant m : merchants)
            if(m.getId().equals(merchant.getId()))
                return "Merchant ID already exist";
        merchants.add(merchant);
        return "Merchant added successfully";
    }
    //3. Update
    public String updateMerchant(String id , Merchant merchant){
        if(!id.equals(merchant.getId()))
            return "ID cannot be changed";
        for(int i=0 ; i<merchants.size() ;i++)
            if(merchant.getId().equals(merchants.get(i).getId())) {
                merchants.set(i, merchant);
                return "Merchant updated successfully";
            }
        return "Merchant ID not found";
    }
    //4. Delete
    public String deleteMerchant(String id ){
        for(Merchant m : merchants)
            if(m.getId().equals(id)){
                merchants.remove(m);
                return "Merchant deleted successfully";
            }
        return "Merchant ID not found";
    }
}
