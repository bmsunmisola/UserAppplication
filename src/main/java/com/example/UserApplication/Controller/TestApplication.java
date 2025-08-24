package com.example.UserApplication.Controller;

import com.example.UserApplication.Services.RestApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("Test")
public class TestApplication {
    @Autowired
    RestApiService restApiService;
    @GetMapping("/helloTestApplication")
    public String getProducts(){

        return restApiService.getTest();
    }

}
