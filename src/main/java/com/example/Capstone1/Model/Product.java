package com.example.Capstone1.Model;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class Product {

    @NotEmpty(message = "Product Id should not be Empty")
    private String id;

    @NotEmpty(message = "Name should not be Empty")
    @Size(min = 3,message = "Name should not be less than 3 letters")
    @Pattern(regexp = "^[A-Za-z]+$",message = "Name can't have numbers") // *****
    private String name;

    @NotNull(message = "Price should not be Empty")
    @Positive(message = "Price should be valid")
    private double price;

    @NotEmpty(message = "Category Id should not be Empty")
    private String categoryId;

    @NotEmpty(message = "Product Type should not be Empty")
    @Pattern(regexp = "^(New|Outlet|Used)$",message = "category must be 'New' or 'Outlet' or 'Used' only ")
    private String productType;





}
