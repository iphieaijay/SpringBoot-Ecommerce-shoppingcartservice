package com.aijay.shoppingcartservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

//@Configuration
//public class WebClientConfig {
//
//    @Bean
//    public WebClientConfig productWebClient() {
//        return WebClient.builder()
//                .baseUrl("http://localhost:8084/api/v1/products")
//                .build();
//    }
//}

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient webClient(WebClient.Builder builder) {
        return builder.build();
    }
}