package com.example.Capstone1.Model;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {


    @NotEmpty(message = "ID should not be Empty")
    private String  id;

    @NotEmpty(message = "Product ID should not be Empty")
    private String  productId;

    @NotEmpty(message = "Merchant ID should not be Empty")
    private String  merchantId;

    @NotNull(message = "Stock can't be Empty")
    @PositiveOrZero(message = "Stock can't be a negative number")
    @Min(value = 10,message = "Starting stock must be at least 10")
    private int stock;



}
