package com.Auth;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@Component
public class StripePay implements Payment{

    @Override
    public void payment(){
        System.out.println("StripePay :::::::: ");
    }

}
