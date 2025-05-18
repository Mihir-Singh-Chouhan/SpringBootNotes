package com.example.IOCExample.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.IOCExample.service.UserService;

@RestController
public class getUser {
   // private final UserService obj;

//    @Autowired
//   public getUser(UserService obj){
//       this.obj = obj;
//    }
    @Autowired
    public UserService obj;  // we can use in both ways

    @GetMapping("user-name")
    public String getnameAPI(){
        return obj.getname();
    }
}
