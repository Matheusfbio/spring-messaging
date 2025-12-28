package br.com.mricroservices.orders.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.mricroservices.orders.model.Orders;
import br.com.mricroservices.orders.service.OrdersService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/orders")
public class OrderController {

  private final RabbitTemplate rabbitTemplate;
  private final OrdersService ordersService;

  public OrderController(RabbitTemplate rabbitTemplate,OrdersService ordersService) {
    this.rabbitTemplate = rabbitTemplate;
    this.ordersService = ordersService;
  } 

  @Value("${broker.queue.process.name}")
  private String routingKey;
  
  @PostMapping
  public String postMethodName(@RequestBody Orders orders) {
    Orders ordersSaved = ordersService.createOrder(orders);
    rabbitTemplate.convertAndSend("", routingKey,ordersSaved.getDescription());
    return "Order created successfully " + orders.getDescription();
  }

  @GetMapping
  public List<Orders> getOrders() {
      return ordersService.getAllOrders();
  }
  
  
}
