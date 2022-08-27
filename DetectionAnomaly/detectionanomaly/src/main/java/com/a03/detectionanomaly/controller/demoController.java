package com.a03.detectionanomaly.controller;

import com.a03.interfaceService.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class demoController {
//    @Autowired
//    private ShopService service;

    @GetMapping(value="/demo")
    public Object demo() {
//        service.seletAllshop(0,9);
        return "测试成功!";
    }
}
