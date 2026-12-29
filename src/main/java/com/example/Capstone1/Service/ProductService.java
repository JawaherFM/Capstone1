package com.example.Capstone1.Service;

import com.example.Capstone1.Model.Category;
import com.example.Capstone1.Model.Product;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@AllArgsConstructor
public class ProductService {

    private final CategoryService categoryService;

    ArrayList<Product> productArrayList = new ArrayList<>();

    //  get
    public ArrayList<Product> getProduct(){
        return productArrayList;
    }

    // add
    public int addProduct(Product product){

        ArrayList<Category> categories = categoryService.getCategory();

        for(Product p : productArrayList){
            if(product.getId().equals(p.getId())){
                return 2;
            }
        }

        for(Category c : categories){
            if(c.getId().equals(product.getCategoryId())){

                productArrayList.add(product);
                return 1;
            }
        }
        return 3;
    }

    // update
    public boolean updateProduct(String id , Product  product){
        for(int i = 0 ; i< productArrayList.size();i++){
            if(productArrayList.get(i).getId().equals(id)){
                productArrayList.set(i,product);
                return true;
            }
        }
        return false;
    }


    // delete
    public boolean deleteProduct(String id){
        for(Product p : productArrayList){
            if(p.getId().equals(id)){
                productArrayList.remove(p);
                return true;
            }
        }
        return false;
    }



    // endpoint to classification product in three type, etch type have their own price
    public int ReturnProducts(String id, String productType,double originalPrice){

        for(Product p : productArrayList){
            if(p.getId().equals(id)){
                if(productType.equalsIgnoreCase("New")){
                    p.setProductType("New");
                    p.setPrice(originalPrice);
                }else if(productType.equalsIgnoreCase("Outlet")){
                    p.setProductType("Outlet");
                    p.setPrice( originalPrice - ( originalPrice * 0.2) );
                }else if(productType.equalsIgnoreCase("Used")){
                    p.setProductType("Used");
                    p.setPrice( originalPrice - ( originalPrice * 0.5) );
                }else{
                    return 2; // product type not correct
                }
                return 1; // successfully done
            }
        }
        return 3; // product id not found
    }


    // get all product by same category
    public ArrayList<Product> getAllProductByCategory(String categoryId){

        ArrayList<Product> allProductByCategory = new ArrayList<>();

        for(Product p : productArrayList){
            if(p.getCategoryId().equals(categoryId)){
                allProductByCategory.add(p);
            }
        }

        return allProductByCategory;

    }










}
