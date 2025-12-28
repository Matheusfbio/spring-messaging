package br.com.mricroservices.orders.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.mricroservices.orders.model.ItemOrder;

public interface ItemOrdersRepository extends JpaRepository<ItemOrder, Long> {
  
}
