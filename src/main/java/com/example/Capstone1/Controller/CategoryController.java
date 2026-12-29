package com.example.Capstone1.Controller;

import com.example.Capstone1.Api.ApiResponse;
import com.example.Capstone1.Model.Category;
import com.example.Capstone1.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;



    // get
    @GetMapping("/get")
    public ResponseEntity<?> getCategory(){
        ArrayList<Category> categoryArrayList = categoryService.getCategory();
        return ResponseEntity.status(200).body(categoryArrayList);
    }


    // add
    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isValid = categoryService.addCategory(category);
        if(isValid){
            return ResponseEntity.status(200).body(new ApiResponse("Category added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Category id is not valid"));
    }


    // update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable String categoryId, @RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = categoryService.updateCategory(categoryId,category);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Category Updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Category not found"));
    }


    // delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable String categoryId){
        boolean isDelete = categoryService.deleteCategory(categoryId);
        if(isDelete){
            return ResponseEntity.status(200).body(new ApiResponse("Category Deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Category not found"));
    }


}
