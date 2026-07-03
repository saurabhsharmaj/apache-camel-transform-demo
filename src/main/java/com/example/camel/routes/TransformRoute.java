package com.example.camel.routes;

import com.example.camel.service.CustomerTransformer;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class TransformRoute extends RouteBuilder {

    private final CustomerTransformer transformer;

    public TransformRoute(CustomerTransformer transformer) {
        this.transformer = transformer;
    }

    @Override
    public void configure() {

        from("timer:test?period=5000")

                .setBody(constant("hello apache camel"))

                .log("Original Message : ${body}")

                .bean(transformer, "transform")

                .log("Transformed Message : ${body}");

    }
}