package br.com.mricroservices.orders.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.mricroservices.orders.model.Orders;

public interface OrdersRepository extends JpaRepository<Orders, Long> {
  
}
