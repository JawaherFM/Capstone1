package com.example.Capstone1.Model;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Merchant {

    @NotEmpty(message = "ID should not be Empty")
    private String  id;

    @NotEmpty(message = "Name should not be Empty")
    @Size(min = 3,message = "Name should not be less than 3 letters")
    private String name;

}
