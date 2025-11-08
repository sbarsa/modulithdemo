package com.sergiubarsa.modulithdemo.domain1.services;

import com.sergiubarsa.modulithdemo.common.CompanyWideEvent;
import com.sergiubarsa.modulithdemo.domain1.entities.Order;
import com.sergiubarsa.modulithdemo.domain1.repos.Domain1Repo;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class Domain1Service {

    private final ApplicationEventPublisher eventPublisher;
    private final Domain1Repo repo;

    Domain1Service(ApplicationEventPublisher eventPublisher, Domain1Repo repo) {
        this.eventPublisher = eventPublisher;
        this.repo = repo;
    }

    @Transactional
    public void placeOrder(Order order) {
        Order savedOrder = repo.save(order);
        eventPublisher.publishEvent(new CompanyWideEvent(savedOrder.getId()));
    }

    public List<Order> getAllOrders() {
        return repo.findAll();
    }
}
