package order.processing.inventory.service;

import order.processing.inventory.entity.Order;
import order.processing.inventory.entity.OrderItem;
import order.processing.inventory.repository.OrderItemRepository;
import order.processing.inventory.repository.OrderRepository;
import order.processing.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private ProductRepository productRepository;

    public Order placeOrder(Order order, List<OrderItem> items) {
        order = orderRepository.save(order); // Save Order First
        for (OrderItem item : items) {
            item.setOrder(order);
            orderItemRepository.save(item); // Save Items
        }
        return order;
    }
}
