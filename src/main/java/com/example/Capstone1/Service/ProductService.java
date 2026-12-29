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

        for(Product productObject : productArrayList){
            if(product.getId().equals(productObject.getId())){
                return 2;
            }
        }

        for(Category categoryObject : categories){
            if(categoryObject.getId().equals(product.getCategoryId())){

                productArrayList.add(product);
                return 1;
            }
        }
        return 3;
    }

    // update
    public boolean updateProduct(String productId , Product  product){
        for(int i = 0 ; i< productArrayList.size();i++){
            if(productArrayList.get(i).getId().equals(productId)){
                productArrayList.set(i,product);
                return true;
            }
        }
        return false;
    }


    // delete
    public boolean deleteProduct(String productId){
        for(Product productObject : productArrayList){
            if(productObject.getId().equals(productId)){
                productArrayList.remove(productObject);
                return true;
            }
        }
        return false;
    }



    // endpoint to classification product in three type, etch type have their own price
    public int ReturnProducts(String productId, String productType,double originalPrice){

        for(Product productObject : productArrayList){
            if(productObject.getId().equals(productId)){

                if(productType.equalsIgnoreCase("New")){
                    productObject.setProductType("New");
                    productObject.setPrice(originalPrice);
                }else if(productType.equalsIgnoreCase("Outlet")){
                    productObject.setProductType("Outlet");
                    productObject.setPrice( originalPrice - ( originalPrice * 0.2) );
                }else if(productType.equalsIgnoreCase("Used")){
                    productObject.setProductType("Used");
                    productObject.setPrice( originalPrice - ( originalPrice * 0.5) );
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

        for(Product productObject : productArrayList){
            if(productObject.getCategoryId().equals(categoryId)){
                allProductByCategory.add(productObject);
            }
        }

        return allProductByCategory;

    }










}
