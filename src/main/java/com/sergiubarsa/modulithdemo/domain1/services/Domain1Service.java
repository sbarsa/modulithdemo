package com.sergiubarsa.modulithdemo.domain1.services;

import com.sergiubarsa.modulithdemo.common.CompanyWideEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
class Domain1Service {

    private final ApplicationEventPublisher eventPublisher;

    Domain1Service(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    void placeOrder() {
        String orderId = UUID.randomUUID().toString();
        eventPublisher.publishEvent(new CompanyWideEvent(orderId));
    }

}
