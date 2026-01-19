package com.Auth;

import org.springframework.stereotype.Component;

@Component
public class RayzorPay implements Payment {
    @Override
   public void payment(){
        System.out.println("RayzorPay ::::::: ");
    }
}
