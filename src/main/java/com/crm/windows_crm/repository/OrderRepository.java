package com.crm.windows_crm.repository;

import com.crm.windows_crm.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
