package com.example.Capstone1.Service;

import com.example.Capstone1.Model.Merchant;
import com.example.Capstone1.Model.MerchantStock;
import com.example.Capstone1.Model.Product;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@AllArgsConstructor
public class MerchantStockService {


    private final ProductService productService;
    private final MerchantService merchantService;

    ArrayList<MerchantStock> merchantStockArrayList = new ArrayList<>();


    // get
    public ArrayList<MerchantStock> getMerchantStock() {
        return merchantStockArrayList;
    }

    // add
    public int addMerchantStock(MerchantStock merchantStock) {

        ArrayList<Product> productArrayList = productService.getProduct();
        ArrayList<Merchant> merchantArrayList = merchantService.getMerchant();


        for(MerchantStock merchantStockObject : merchantStockArrayList){
            if(merchantStockObject.getId().equalsIgnoreCase(merchantStock.getId())){
                return 2; //
            }
        }

        for(int i =  0; i<productArrayList.size();i++){
            if(productArrayList.get(i).getId().equals(merchantStock.getProductId())){

                for(int j = 0; j<merchantArrayList.size();j++){
                    if(merchantArrayList.get(j).getId().equals(merchantStock.getMerchantId())){

                        merchantStockArrayList.add(merchantStock);
                        return 1; // successfully
                    }
                }
                return 3; // MerchantId not found
            }
        }

        return 4; // ProductId not found
    }

    // update
    public boolean updateMerchantStock(String merchantStockId, MerchantStock merchantStock) {
        for (int i = 0; i < merchantStockArrayList.size(); i++) {
            if (merchantStockArrayList.get(i).getId().equals(merchantStockId)) {
                merchantStockArrayList.set(i, merchantStock);
                return true;
            }
        }
        return false;
    }

    // delete
    public boolean deleteMerchantStock(String merchantStockId) {
        for (MerchantStock merchantStockObject : merchantStockArrayList) {
            if (merchantStockObject.getId().equals(merchantStockId)) {
                merchantStockArrayList.remove(merchantStockObject);
                return true;
            }
        }
        return false;
    }


    // endpoint number 11 , merchant can add more stocks of product
    public boolean addMoreStock(String productID, String merchantID, int amountOfStock) {

        for (MerchantStock merchantStockObject : merchantStockArrayList) {
            if ((merchantStockObject.getProductId().equals(productID)) && (merchantStockObject.getMerchantId().equals(merchantID))) {
                merchantStockObject.setStock(merchantStockObject.getStock() + amountOfStock);
                return true;
            }
        }
        return false;
    }








}


