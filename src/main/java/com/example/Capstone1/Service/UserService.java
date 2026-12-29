package com.example.Capstone1.Service;


import com.example.Capstone1.Model.MerchantStock;
import com.example.Capstone1.Model.Product;
import com.example.Capstone1.Model.User;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@AllArgsConstructor
public class UserService {

    private final MerchantStockService merchantStockService;

    private final ProductService productService;


    ArrayList<User> userArrayList = new ArrayList<>();


    // get
    public ArrayList<User> getUser(){
        return userArrayList;
    }

    // add
    public int addUser(User user){

        for(User userObject : userArrayList){
            if(userObject.getId().equals(user.getId())){
                return 2; // user id already use
            }
            if(userObject.getUsername().equals(user.getUsername())){
                return 3; // username already use
            }

        }
        userArrayList.add(user);
        return 1; // successfully done
    }

    // update
    public boolean updateUser(String userId, User user){
        for(int i = 0; i< userArrayList.size();i++){
            if(userArrayList.get(i).getId().equals(userId)){
                userArrayList.set(i,user);
                return true;
            }
        }
        return false;
    }

    // delete
    public boolean deleteUser(String userId ){
        for(User userObject : userArrayList){
            if(userObject.getId().equals(userId)){
                userArrayList.remove(userObject);
                return true;
            }
        }
        return false;
    }


    // endpoint 12, user can buy a product directly
    public int buyProduct(String userId, String productId, String merchantId){

        ArrayList<MerchantStock> merchantStocks = merchantStockService.getMerchantStock();
        ArrayList<Product> products = productService.getProduct();

        for(User userObject : userArrayList){
            if(userObject.getId().equals(userId)){

                for(MerchantStock merchantStockObject : merchantStocks){
                    if(  (merchantStockObject.getProductId().equals(productId)) && (merchantStockObject.getMerchantId().equals(merchantId))  ){

                        if(merchantStockObject.getStock()<=0){
                            return 2; // stock is empty
                        }

                        for(Product productObject : products){
                            if(productObject.getId().equals(productId)){
                                if(userObject.getBalance() >= productObject.getPrice()){
                                    merchantStockObject.setStock(merchantStockObject.getStock() - 1); // reduce the stock
                                    userObject.getCart().add(productId); // add product to user cart
                                    userObject.setBalance(userObject.getBalance() - productObject.getPrice()); //
                                    return 1; // successfully
                                }else{
                                    return 3; // user balance less than product price
                                }
                            }
                        }
                    }
                }
                return 4; // product or merchantID not found
            }
        }

        return 5; // User not found
    }



    // 1. endpoints to Calculates the user loyalty points Based on the total of his cart (price / 6.0)
    public int userPoints(String userId) {

        ArrayList<Product> products = productService.getProduct();

        double tempPoints = 0.0;

        for (User userObject : userArrayList) {
            if (userObject.getId().equals(userId)) {

                if(userObject.getCart().isEmpty()){
                    return 2; // user cart is empty
                }

                for (int i = 0; i < userObject.getCart().size(); i++) {

                    for (Product productObject : products) {
                        if (productObject.getId().equals(userObject.getCart().get(i))) {
                            tempPoints = tempPoints + (productObject.getPrice() / 6.0);
                        }
                    }
                }

                userObject.setPoints((int)tempPoints);
                return 1; // done successfully
            }
        }
        return 3; // user not found
    }




    // 2. endpoints to transfer user point into balance by (100 points = 1 $)
    public int transferPointsIntoBalance(String userId){

        for(User userObject : userArrayList){
            if(userObject.getId().equals(userId)){

                if(userObject.getPoints() >= 100){

                    int remainingPoints = userObject.getPoints() % 100;
                    int bounceBalance = userObject.getPoints() / 100;

                    userObject.setPoints(remainingPoints);
                    userObject.setBalance(userObject.getBalance() + bounceBalance );
                    return 1; // done successfully
                }else{
                    return 2; // points not enough to transfer
                }

            }
        }
        return 3; // user not found
    }


    //3. endpoints to Calculates the user total cart price
    public int userTotalCart(String userId){

        ArrayList<Product> products = productService.getProduct();

        double tempTotal = 0;

        for(User userObject : userArrayList){
            if(userObject.getId().equals(userId)){

                if(userObject.getCart().isEmpty()){
                    return 2; // user cart is empty
                }

                for(int i = 0; i< userObject.getCart().size();i++){

                    for(Product productObject : products){

                        if(productObject.getId().equals(userObject.getCart().get(i))){
                            tempTotal = tempTotal + productObject.getPrice();
                        }
                    }
                }
                userObject.setTotalCart(tempTotal);
                return 1; // done successfully
            }
        }
        return 3; // user id not found
    }


    // 4. endpoints to share user cart with another user
    public int shareCart(String userId, String secondUserId){

        for(User firestUser : userArrayList){
            if(firestUser.getId().equals(userId)){

                for(User secondUser : userArrayList){
                    if(secondUser.getId().equals(secondUserId)){

                        if( (firestUser.getCart().isEmpty()) ) {
                            return 2; // user cart is empty
                        }

                        for (int i =0;i<firestUser.getCart().size();i++){

                            secondUser.getCart().add(firestUser.getCart().get(i));
                        }
                        return 1; // successfully shared cart
                    }
                }
                return 3; // second user id not found
            }
        }
        return 4;// user id not found
    }


    // 5. endpoint to set a coupon for user from Admin
    public int setCoupon(String adminId, String userId, String userCoupon ){

//        if(   !( role.equalsIgnoreCase("Admin") )  ){
//            return 2; // role not admin
//        }

        for (User userAdmin: userArrayList){
            if(  userAdmin.getId().equals(adminId)  ){
                if(  userAdmin.getRole().equals("Admin")  ){

                    for(User userObject: userArrayList){
                        if(userObject.getId().equals(userId)){

                            if( !(userObject.getDiscountCoupon().isEmpty()) ){

                                return 3; // user have coupon
                            }

                            userObject.setDiscountCoupon(userCoupon);
                            return 1; // successfully set a coupon to user
                        }
                    }
                    return 4; //  user id not found
                }
                return 5;// user not admin, not allowed
            }
        }
        return 6;// Admin id not found
    }



    // 6. endpoint to get a discount by coupon once
    public int getDiscountByCoupon(String userId,String coupon){

        for(User userObject : userArrayList){
            if(userObject.getId().equals(userId)){

                if(userObject.getDiscountCoupon().equals(coupon)){

                    if(userObject.isDiscountApply()){
                        return 2; // discount it already apply
                    }

                    if(userObject.getCart().isEmpty()){
                        return 3; //  user cart is empty
                    }

                    userObject.setTotalCart(userObject.getTotalCart() - (userObject.getTotalCart() * 0.1) );
                    userObject.setDiscountApply(true);
                    return 1; // successfully
                }
                return 4;  // coupon not correct or not found
            }
        }
        return 5;  // if product not found
    }



}
