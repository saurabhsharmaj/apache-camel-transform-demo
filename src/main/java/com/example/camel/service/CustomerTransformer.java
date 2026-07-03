package com.example.camel.service;

import org.springframework.stereotype.Component;

@Component
public class CustomerTransformer {

    public String transform(String body) {

        return body.toUpperCase();

    }

}