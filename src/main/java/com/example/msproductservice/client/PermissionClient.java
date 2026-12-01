package com.example.msproductservice.client;

import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class PermissionClient {
    public boolean hasPermission (long userId,String product,String action){

        if (userId == 1 && Objects.equals(product, "product") && action.equals("DELETE")) {
            return true;
        }
        return false;
    }
}
