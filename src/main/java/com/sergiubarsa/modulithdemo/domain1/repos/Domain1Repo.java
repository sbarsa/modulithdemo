package com.sergiubarsa.modulithdemo.domain1.repos;

import com.sergiubarsa.modulithdemo.domain1.entities.Order;
import org.springframework.data.repository.ListCrudRepository;

public interface Domain1Repo extends ListCrudRepository<Order, Long> {}
