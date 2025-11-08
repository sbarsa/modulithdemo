package com.sergiubarsa.modulithdemo.domain1.controllers;

import com.sergiubarsa.modulithdemo.domain1.entities.Order;
import com.sergiubarsa.modulithdemo.domain1.services.Domain1Service;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class Domain1GraphqlController {

    private final Domain1Service service;

    Domain1GraphqlController(Domain1Service service) {
        this.service = service;
    }

    @QueryMapping
    public List<Order> orders() {
        return service.getAllOrders();
    }
}
