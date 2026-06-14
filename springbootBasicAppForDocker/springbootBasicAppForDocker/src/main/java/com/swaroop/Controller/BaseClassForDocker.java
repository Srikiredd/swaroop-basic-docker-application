package com.swaroop.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BaseClassForDocker {
    @GetMapping("/get/data")
    public String getData(){
        String res="running my docker desktop successfully ";
        return res;
    }

}
