package com.example.Capstone1.Service;

import com.example.Capstone1.Model.Merchant;
import com.example.Capstone1.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantService {

    ArrayList<Merchant> merchantArrayList = new ArrayList<>();




    // get
    public ArrayList<Merchant> getMerchant(){
        return merchantArrayList;
    }


    // add
    public boolean addMerchant(Merchant merchant){

        for(Merchant merchantObject : merchantArrayList){
            if(merchantObject.getId().equals(merchant.getId())){
                return false;
            }
        }

        merchantArrayList.add(merchant);
        return true;
    }


    // update
    public boolean updateMerchant(String merchantId, Merchant merchant){
        for ( int i = 0; i< merchantArrayList.size();i++){
            if(merchantArrayList.get(i).getId().equals(merchantId)){
                merchantArrayList.set(i,merchant);
                return true;
            }
        }
        return false;
    }


    // delete
    public boolean deleteMerchant(String merchantId){
        for(Merchant merchantObject : merchantArrayList){
            if(merchantObject.getId().equals(merchantId)){
                merchantArrayList.remove(merchantObject);
                return true;
            }
        }
        return false;
    }




}
