package com.example.Capstone1.Controller;

import com.example.Capstone1.Api.ApiResponse;
import com.example.Capstone1.Model.MerchantStock;
import com.example.Capstone1.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;


    // get
    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStock(){
        ArrayList<MerchantStock> merchantStockArrayList = merchantStockService.getMerchantStock();
        return ResponseEntity.status(200).body(merchantStockArrayList);
    }


    // add
    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@RequestBody @Valid MerchantStock merchantStock, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        int checkAdd = merchantStockService.addMerchantStock(merchantStock);

        switch (checkAdd){
            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("Product added successfully"));

            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("merchantStock ID it is already exists"));

            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));

            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("Product not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("not found"));
        }

    }



    // update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String merchantStockId, @RequestBody @Valid MerchantStock merchantStock,Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdate = merchantStockService.updateMerchantStock(merchantStockId,merchantStock);
        if(isUpdate){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock Updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant Stock not found "));

    }


    // delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String merchantStockId){

        boolean isDelete = merchantStockService.deleteMerchantStock(merchantStockId);
        if(isDelete){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant Stock not found "));
    }


    @PutMapping("/add-more-stock/{productID}/{merchantID}/{amountOfStock}")
    public ResponseEntity<?> addMoreStock(@PathVariable String productID, @PathVariable String merchantID,@PathVariable int amountOfStock){

        boolean isValidToAdd = merchantStockService.addMoreStock(productID,merchantID,amountOfStock);
        if(isValidToAdd){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock Added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant Stock not found "));
    }


}
