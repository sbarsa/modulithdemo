package com.sergiubarsa.modulithdemo.domain2.services;

import com.sergiubarsa.modulithdemo.common.CompanyWideEvent;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Service;

@Service
class Domain2Service {

    @ApplicationModuleListener
    void executeDomain2Logic(CompanyWideEvent event) throws InterruptedException {
        Thread.sleep(5000);
        System.out.println("Printing from domain 2 event.orderId() = " + event.orderId());
    }
}
