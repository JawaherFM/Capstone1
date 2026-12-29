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

        for(User u : userArrayList){
            if(u.getId().equals(user.getId())){
                return 2; // user id already use
            }
            if(u.getUsername().equals(user.getUsername())){
                return 3; // username already use
            }

        }
        userArrayList.add(user);
        return 1; // successfully done
    }

    // update
    public boolean updateUser(String id, User user){
        for(int i = 0; i< userArrayList.size();i++){
            if(userArrayList.get(i).getId().equals(id)){
                userArrayList.set(i,user);
                return true;
            }
        }
        return false;
    }

    // delete
    public boolean deleteUser(String id ){
        for(User u : userArrayList){
            if(u.getId().equals(id)){
                userArrayList.remove(u);
                return true;
            }
        }
        return false;
    }


    // endpoint 12, user can buy a product directly
    public int buyProduct(String id, String productId, String merchantId){

        ArrayList<MerchantStock> merchantStocks = merchantStockService.getMerchantStock();
        ArrayList<Product> products = productService.getProduct();

        for(User u : userArrayList){
            if(u.getId().equals(id)){

                for(MerchantStock m : merchantStocks){
                    if(  (m.getProductId().equals(productId)) && (m.getMerchantId().equals(merchantId))  ){

                        if(m.getStock()<=0){
                            return 2; // stock is empty
                        }

                        for(Product p : products){
                            if(p.getId().equals(productId)){
                                if(u.getBalance() >= p.getPrice()){
                                    m.setStock(m.getStock() - 1); // reduce the stock
                                    u.getCart().add(productId); // add product to user cart
                                    u.setBalance(u.getBalance() - p.getPrice()); //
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
    public int userPoints(String id) {

        ArrayList<Product> products = productService.getProduct();

        double tempPoints = 0.0;

        for (User u : userArrayList) {
            if (u.getId().equals(id)) {

                if(u.getCart().isEmpty()){
                    return 2; // user cart is empty
                }

                for (int i = 0; i < u.getCart().size(); i++) {

                    for (Product p : products) {
                        if (p.getId().equals(u.getCart().get(i))) {
                            tempPoints = tempPoints + (p.getPrice() / 6.0);
                        }
                    }
                }

                u.setPoints((int)tempPoints);
                return 1; // done successfully
            }
        }
        return 3; // user not found
    }




    // 2. endpoints to transfer user point into balance by (100 points = 1 $)
    public int transferPointsIntoBalance(String id){

        for(User u : userArrayList){
            if(u.getId().equals(id)){

                if(u.getPoints() >= 100){

                    int remainingPoints = u.getPoints() % 100;
                    int bounceBalance = u.getPoints() / 100;

                    u.setPoints(remainingPoints);
                    u.setBalance(u.getBalance() + bounceBalance );
                    return 1; // done successfully
                }else{
                    return 2; // points not enough to transfer
                }

            }
        }
        return 3; // user not found
    }


    //3. endpoints to Calculates the user total cart price
    public int userTotalCart(String id){

        ArrayList<Product> products = productService.getProduct();

        double tempTotal = 0;

        for(User u : userArrayList){
            if(u.getId().equals(id)){

                if(u.getCart().isEmpty()){
                    return 2; // user cart is empty
                }

                for(int i = 0; i< u.getCart().size();i++){

                    for(Product p : products){

                        if(p.getId().equals(u.getCart().get(i))){
                            tempTotal = tempTotal + p.getPrice();
                        }
                    }
                }
                u.setTotalCart(tempTotal);
                return 1; // done successfully
            }
        }
        return 3; // user id not found
    }


    // 4. endpoints to share user cart with another user
    public int shareCart(String id, String secondUserId){

        for(User u : userArrayList){
            if(u.getId().equals(id)){

                for(User s : userArrayList){
                    if(s.getId().equals(secondUserId)){

                        if( (u.getCart().isEmpty()) ) {
                            return 2; // user cart is empty
                        }

                        for (int i =0;i<u.getCart().size();i++){

                            s.getCart().add(u.getCart().get(i));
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
    public int setCoupon(String id, String role, String userId, String userCoupon ){

        if(   !( role.equalsIgnoreCase("Admin") )  ){
            return 2; // role not admin
        }

        for (User a: userArrayList){
            if(  a.getId().equals(id)  ){
                if(  a.getRole().equals(role)  ){

                    for(User u: userArrayList){
                        if(u.getId().equals(userId)){

                            if( !(u.getDiscountCoupon().isEmpty()) ){

                                return 3; // user have coupon
                            }

                            u.setDiscountCoupon(userCoupon);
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
    public int getDiscountByCoupon(String id,String coupon){

        for(User u : userArrayList){
            if(u.getId().equals(id)){

                if(u.getDiscountCoupon().equals(coupon)){

                    if(u.isDiscountApply()){
                        return 2; // discount it already apply
                    }

                    if(u.getCart().isEmpty()){
                        return 3; //  user cart is empty
                    }

                    u.setTotalCart(u.getTotalCart() - (u.getTotalCart() * 0.1) );
                    u.setDiscountApply(true);
                    return 1; // successfully
                }
                return 4;  // coupon not correct or not found
            }
        }
        return 5;  // if product not found
    }



}
