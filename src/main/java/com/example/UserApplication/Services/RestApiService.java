package com.example.UserApplication.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class RestApiService {

    @Autowired
    private RestTemplate restTemplate;

    public List getPost() {
        String url = "http://localhost:8099/items";
        return restTemplate.getForObject(url, List.class);
    }

    record Product(String description, String productName, Integer price, Integer amount){

    }

    public String createProduct(Object product) {
        String url = "http://localhost:8099/create";
        ResponseEntity<Product> prod = restTemplate.postForEntity(url, product, Product.class);
        return "done";
    }

    public String getTest() {
        String url = "http://localhost:8096/hello";
        return restTemplate.getForObject(url, String.class);
    }

    public List getWithWebClient(){
        WebClient.Builder builder = WebClient.builder();
        String url = "http://localhost:8099/items";


        List products  = builder.build()
                .get()
                .uri(url)
                .retrieve()
                .bodyToMono(List.class)
                .block();

        return products;
    }

    public String postWithWebClient(Object product){
        WebClient.Builder builder = WebClient.builder();
        String url = "http:localhost:8099/items";

        builder.build()
                .post()
                .uri(url)
                .bodyValue(product)
                .retrieve()
                .bodyToMono(List.class);

        return "";
    }

    public String createProductWebClient(Object product){
        WebClient.Builder builder = WebClient.builder();
        String url = "http://localhost:8099/create";

        return builder.build().post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(product)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
