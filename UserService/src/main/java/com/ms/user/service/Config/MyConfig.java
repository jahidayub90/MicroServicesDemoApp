package com.ms.user.service.Config;


import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class MyConfig {

    @Bean
    @LoadBalanced // jb yek se jiyada multiple intances  hote hai to load ko balance karta hai (Load distribute karna)
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }

}
