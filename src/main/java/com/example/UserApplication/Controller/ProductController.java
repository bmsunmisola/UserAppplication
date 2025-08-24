package com.example.UserApplication.Controller;

import com.example.UserApplication.Models.Product;
import com.example.UserApplication.Repository.UserRepository;
import com.example.UserApplication.Services.CircuitBreakerService;
import com.example.UserApplication.Services.RestApiService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Products")
public class ProductController {

    @Autowired
    UserRepository userRepository;

    @Autowired
    RestApiService restApiService;

    @Autowired
    CircuitBreakerService circuitBreakerService;

    @PostMapping("/createProduct")
    public String createItem(@RequestBody Product product) {
        Product prod = new Product(product.getDescription(),
                product.getProductName(),
                product.getPrice(),
                product.getAmount());
        return restApiService.createProduct(prod);
    }

    @GetMapping("/getProducts")
    public List<Product> getProducts() {
        return restApiService.getPost();
    }

    @GetMapping("/getProductsFlux")
    public List<Product> getProducts2() {
        return restApiService.getWithWebClient();
    }

    @PostMapping("/createProductsFlux")
    public String postProducts2(@RequestBody Product product) {
        Product prod = new Product(product.getDescription(),
                product.getProductName(),
                product.getPrice(),
                product.getAmount());
        return restApiService.createProductWebClient(prod);
    }

    @CircuitBreaker(name = "myServiceCircuitBreaker", fallbackMethod = "fallbackMethod")
    @GetMapping("/fallback")
    public ResponseEntity<String> getMeth() {
        if (circuitBreakerService.someMethod() == 1) {
            return new ResponseEntity<>("Service call succeeded", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Service Failed", HttpStatus.BAD_GATEWAY);
        }
    }

    public ResponseEntity<String> fallbackMethod(Throwable throwable) {
        return new ResponseEntity<>(
                "Fallback response due to error: " + throwable.getMessage(),
                HttpStatus.FORBIDDEN);
    }

    @GetMapping("/fallback2")
    public String getMeths() {
        return "ok";
    }
}
