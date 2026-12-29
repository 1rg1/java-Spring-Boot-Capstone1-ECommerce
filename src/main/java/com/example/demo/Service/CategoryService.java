package com.example.demo.Service;

import com.example.demo.Model.Category;
import com.example.demo.Model.MerchantStock;
import com.example.demo.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CategoryService {

    ArrayList<Category> categories = new ArrayList<>();

    //1. Get
    public ArrayList<Category> getAllCategories(){
        return categories;
    }

    //2. Add
    public String addCategory(Category category){
        for(Category c : categories)
            if(c.getId().equals(category.getId()))
                return "Category ID already exist";
        categories.add(category);
        return "Category added successfully";
    }
    //3. Update
    public String updateCategory(String id , Category category){
        if(!id.equals(category.getId()))
            return "ID cannot be changed";
        for(int i=0 ; i<categories.size() ;i++)
            if(category.getId().equals(categories.get(i).getId())) {
                categories.set(i, category);
                return "Category updated successfully";
            }
        return "Category ID not found";
    }
    //4. Delete
    public String deleteCategory(String id ){
        for(Category u : categories)
            if(u.getId().equals(id)){
                categories.remove(u);
                return "Category deleted successfully";
            }
        return "Category ID not found";
    }
}
