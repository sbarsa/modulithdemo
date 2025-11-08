package com.sergiubarsa.modulithdemo.domain1.controllers;

import com.sergiubarsa.modulithdemo.domain1.entities.Order;
import com.sergiubarsa.modulithdemo.domain1.services.Domain1Service;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Domain1Controller {

    private final Domain1Service service;

    public Domain1Controller(Domain1Service service) {
        this.service = service;
    }

    @PostMapping("/orders")
    public ResponseEntity<String> addOrder(@RequestBody Order order) {
        this.service.placeOrder(order);
        return ResponseEntity.ok("OK");
    }

    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return this.service.getAllOrders();
    }

}
