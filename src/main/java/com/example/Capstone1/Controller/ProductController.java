package com.example.Capstone1.Controller;

import com.example.Capstone1.Api.ApiResponse;
import com.example.Capstone1.Model.Category;
import com.example.Capstone1.Model.Product;
import com.example.Capstone1.Service.CategoryService;
import com.example.Capstone1.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;


    // get
    @GetMapping("/get")
    public ResponseEntity<?> getProduct() {
        ArrayList<Product> productArrayList = productService.getProduct();
        return ResponseEntity.status(200).body(productArrayList);
    }

    // add
    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody @Valid Product product, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        int productValid = productService.addProduct(product);

        switch (productValid){
            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("Product added successfully"));

            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Product ID it is already exists"));

            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("Category ID not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("not found"));
        }

    }


    // update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable String productId,@RequestBody @Valid Product product, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = productService.updateProduct(productId,product);
        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Product updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
    }


    // delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String productId){
        boolean isDeleted = productService.deleteProduct(productId);
        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Product deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
    }



    @PutMapping("/return-products/{id}/{productType}/{originalPrice}")
    public ResponseEntity<?> ReturnProducts(@PathVariable String productId, @PathVariable String productType, @PathVariable double originalPrice){

        int returnStatus = productService.ReturnProducts(productId,productType,originalPrice);

        switch (returnStatus){
            case 1 :
                return ResponseEntity.status(200).body(new ApiResponse("Product Return successfully"));

            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Product Type not found"));

            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("Product not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("Product Are not found"));
        }
    }



    @GetMapping("/get-all-product-by-category/{categoryId}")
    public ResponseEntity<?> getAllProductByCategory(@PathVariable String categoryId){

        ArrayList<Product> allProductByCategory = productService.getAllProductByCategory(categoryId);

        if(allProductByCategory.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No Product whit this category"));
        }

        return ResponseEntity.status(200).body(allProductByCategory);

    }









}
