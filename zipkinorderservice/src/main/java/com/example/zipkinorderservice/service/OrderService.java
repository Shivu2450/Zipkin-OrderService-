package com.example.zipkinorderservice.service;
 
import com.example.zipkinorderservice.model.Order;
import io.micrometer.tracing.Tracer;
import io.micrometer.tracing.Span;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
 
import java.util.List;
import java.util.Map;
 
@Service
public class OrderService {
@Autowired
    private RestTemplate restTemplate;
    private final Tracer tracer;
 
    public OrderService(RestTemplate restTemplate, Tracer tracer) {
        this.restTemplate = restTemplate;
        this.tracer = tracer;
    }
 
    public List<Order> getOrders() {
        // Create a custom span for Zipkin tracing
        Span newSpan = tracer.nextSpan().name("fetch-orders-from-product-service").start();
        try (Tracer.SpanInScope ws = tracer.withSpan(newSpan)) {
 
            String productServiceUrl = "http://localhost:8081/products";
            List<Map<String, Object>> products = restTemplate.getForObject(productServiceUrl, List.class);
 
            return products.stream()
                    .map(p -> new Order(
                            Long.valueOf(p.get("id").toString()),
                            p.get("name").toString(),
                            Double.parseDouble(p.get("price").toString())
                    ))
                    .toList();
 
        } finally {
            newSpan.end();
        }
    }
}