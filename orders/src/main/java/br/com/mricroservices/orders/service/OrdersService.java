package br.com.mricroservices.orders.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.mricroservices.orders.model.ItemOrder;
import br.com.mricroservices.orders.model.Orders;
import br.com.mricroservices.orders.repository.OrdersRepository;

@Service
public class OrdersService {
  
  private final OrdersRepository ordersRepository;

  public OrdersService(OrdersRepository ordersRepository) {
    this.ordersRepository = ordersRepository;
  }

  public Orders createOrder(Orders order) {
    if (order.getItems() != null) {
      for (ItemOrder item : order.getItems()) {
        item.setOrders(order);
      }
    }
    return ordersRepository.save(order);
  }

  public List<Orders> getAllOrders() {
    return ordersRepository.findAll();
  }
}
