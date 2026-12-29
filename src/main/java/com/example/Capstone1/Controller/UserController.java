package com.example.Capstone1.Controller;


import com.example.Capstone1.Api.ApiResponse;
import com.example.Capstone1.Model.User;
import com.example.Capstone1.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    // get
    @GetMapping("/get")
    public ResponseEntity<?> getUser(){
        ArrayList<User> userArrayList = userService.getUser();
        return ResponseEntity.status(200).body(userArrayList);
    }


    // add
    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        int userValid =  userService.addUser(user);

        switch (userValid){
            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("User added successfully"));

            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("This id is not valid"));

            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("This Username isn't available"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("Not successful"));
        }

    }


    // update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String userId,@RequestBody @Valid User user,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdate = userService.updateUser(userId,user);
        if(isUpdate){
            return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    // delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String userId){
        boolean isDelete = userService.deleteUser(userId);
        if(isDelete){
            return ResponseEntity.status(200).body(new ApiResponse("User Deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }



    @PutMapping("/user-buy-product/{id}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId){

        int userByProduct =  userService.buyProduct(userId,productId,merchantId);
        switch (userByProduct){
            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("User successfully bought a product"));

            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Sorry, Stock is Empty"));

            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("User Balance not Enough"));

            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("Product not found"));

            case 5:
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("Unable to complete purchase"));
        }

    }


    @PutMapping("/user-points/{id}")
    public ResponseEntity<?> userPoints(@PathVariable String userId){

        int checkUserPoints  = userService.userPoints(userId);

        switch (checkUserPoints){

            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("User has successfully received the points."));

            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("User cart is empty"));

            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("Unable to process user points"));
        }

    }


    @PutMapping("/transfer-points-into-balance/{id}")
    public ResponseEntity<?> transferPointsIntoBalance(@PathVariable String userId){

        int transferPoints  = userService.transferPointsIntoBalance(userId);

        switch (transferPoints){

            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("User Points has Successfully transfer to the User Balance "));

            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("User points not enough to transfer"));

            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("Unable to process user points"));
        }

    }


    @PutMapping("/user-total-cart/{id}")
    public ResponseEntity<?> userTotalCart(@PathVariable String userId){

        int checkUserTotal  = userService.userTotalCart(userId);

        switch (checkUserTotal){

            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("Successfully collecting total user cart "));

            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("User cart is empty"));

            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("Unable to process user cart"));
        }

    }


    @PutMapping("/user-share-cart/{id}/{secondUserId}")
    public ResponseEntity<?> shareCart(@PathVariable String userId, @PathVariable String secondUserId){

        int checkShareCart = userService.shareCart(userId,secondUserId);

        switch (checkShareCart){
            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("Successfully Shared Cart"));

            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("User cart is empty"));

            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("Second User not found"));

            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("Unable to process user cart"));
        }

    }


    @PutMapping("/set-coupon-to-user/{adminId}/{role}/{userId}/{userCoupon}")
    public ResponseEntity<?> setCoupon( @PathVariable String adminId,@PathVariable String userId, @PathVariable String userCoupon ){

        int checkValid = userService.setCoupon(adminId,userId,userCoupon);

        switch (checkValid){
            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("Coupon Successfully added to user "));

            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("You do not have permission to access"));

            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("User have coupon already"));

            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));

            case 5:
                return ResponseEntity.status(400).body(new ApiResponse("User not Admin"));

            case 6:
                return ResponseEntity.status(400).body(new ApiResponse("Admin not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("Unable to apply coupon"));

        }
    }



    @PutMapping("/get-discount-by-coupon/{id}/{coupon}")
    public ResponseEntity<?> getDiscountByCoupon(@PathVariable String userId, @PathVariable String coupon){

        int discount = userService.getDiscountByCoupon(userId, coupon);

        switch (discount){
            case 1 :
                return ResponseEntity.status(200).body(new ApiResponse("Discount is successfully apply"));

            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Discount is already apply before"));

            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("User cart is empty"));

            case 4:
                return ResponseEntity.status(400).body(new ApiResponse("Coupon not correct"));

            case 5:
                return ResponseEntity.status(400).body(new ApiResponse("Product  not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("Unable to apply coupon"));
        }
    }



}
