package com.sergiubarsa.modulithdemo.domain2.services;

import com.sergiubarsa.modulithdemo.common.CompanyWideEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class Domain2Service {


    @EventListener
    @Async
    void executeDomain2Logic(CompanyWideEvent event) throws InterruptedException {
        Thread.sleep(5000);
        System.out.println("Printing from domain 2 event.orderId() = " + event.orderId());
    }
}
