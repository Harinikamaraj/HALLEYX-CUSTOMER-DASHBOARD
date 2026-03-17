package com.halleyx.backend.Controller;

import com.halleyx.backend.model.Order;
import com.halleyx.backend.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository repository;

    public OrderController(OrderRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return repository.save(order);
    }

    @GetMapping
    public List<Order> getOrders() {
        return repository.findAll();
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable String id) {
        repository.deleteById(id);
    }
}
