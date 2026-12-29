package com.example.Capstone1.Controller;


import com.example.Capstone1.Api.ApiResponse;
import com.example.Capstone1.Model.Merchant;
import com.example.Capstone1.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService merchantService;


    // get
    @GetMapping("/get")
    public ResponseEntity<?> getMerchant(){
        ArrayList<Merchant>  merchantArrayList = merchantService.getMerchant();
        return ResponseEntity.status(200).body(merchantArrayList);
    }


    // add
    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@RequestBody @Valid Merchant merchant, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isValid = merchantService.addMerchant(merchant);
        if(isValid){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant id is not valid"));
    }


    // update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable String merchantId,@RequestBody @Valid Merchant merchant,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdate = merchantService.updateMerchant(merchantId,merchant);
        if(isUpdate){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant Updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant not founf"));
    }


    // delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable String merchantId){
        boolean isDelete = merchantService.deleteMerchant(merchantId);
        if(isDelete){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
    }



}
