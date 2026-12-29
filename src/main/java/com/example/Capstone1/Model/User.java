package com.example.Capstone1.Model;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;

@Data
@AllArgsConstructor
public class User {

    @NotEmpty(message = "ID should not be Empty")
    private String id;

    @NotEmpty(message = "User Name should not be Empty")
    @Size(min = 6,message ="User name must have at least 6 letters" )
    private String username;

    @NotEmpty(message = "Password should not be Empty")
    @Size(min = 7, max = 20, message ="Password should be at least 7 character" )
    @Pattern(regexp = "((?=.*\\d)(?=.*[a-z])(?=.*[A-Z]).{7,20})",message = "Password should have numbers and letters, and between 7 - 20 character")
    private String password;

    @NotEmpty(message = "Email should not be Empty")
    @Email(message = "Email should be valid")
    private String email;

    @NotEmpty(message = "Role should not be Empty")
    @Pattern(regexp = "^(Admin|Customer)$",message = "Role must be 'Admin' or 'Customer' only ")
    private String role;

    @Positive(message = "Balance should be a valid number")
    private double balance;

    @PositiveOrZero(message = "Points can't be negative")
    private int points = 0;


    @Size(max = 5,message = "Discount Coupon should be 5 characters only ")
    private String discountCoupon ;

    private boolean isDiscountApply = false;

    private double totalCart;

    private ArrayList<String> cart  = new ArrayList<>();



}
