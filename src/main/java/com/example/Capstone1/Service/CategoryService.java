package com.example.Capstone1.Service;


import com.example.Capstone1.Model.Category;
import com.example.Capstone1.Model.Merchant;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CategoryService {


    ArrayList<Category> categoryArrayList = new ArrayList<>();


    // get
    public ArrayList<Category> getCategory(){
        return categoryArrayList;
    }


    // add
    public boolean addCategory(Category category){

        for(Category categoryObject : categoryArrayList){
            if(categoryObject.getId().equals(category.getId())){
                return false;
            }
        }

        categoryArrayList.add(category);
        return true;
    }

    // update
    public boolean updateCategory(String categoryId, Category category){
        for (int i = 0; i< categoryArrayList.size();i++){
            if(categoryArrayList.get(i).getId().equals(categoryId)){
                categoryArrayList.set(i,category);
                return true;
            }
        }

        return false;
    }


    // delete
    public boolean deleteCategory(String categoryId){
        for (Category categoryObject : categoryArrayList){
            if(categoryObject.getId().equals(categoryId)){
                categoryArrayList.remove(categoryObject);
                return true;
            }
        }
        return false;
    }






}
