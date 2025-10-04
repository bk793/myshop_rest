package order.processing.inventory.controller;

import order.processing.inventory.dto.OrderRequest;
import order.processing.inventory.entity.Order;
import order.processing.inventory.entity.OrderItem;
import order.processing.inventory.entity.Product;
import order.processing.inventory.repository.OrderItemRepository;
import order.processing.inventory.repository.OrderRepository;
import order.processing.inventory.repository.ProductRepository;
import order.processing.inventory.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private ProductRepository productRepository;


    @PostMapping
    public Order placeOrder(@RequestBody OrderRequest request) {
        Order savedOrder = orderRepository.save(request.getOrder()); // Save Order First

        List<OrderItem> items = request.getOrderItems().stream()
                .map(dto -> {
                    Product product = productRepository.findById(dto.getProductId())
                            .orElseThrow(() -> new RuntimeException("Product not found!"));

                    return new OrderItem(
                            null, // Auto-generated ID
                            savedOrder, // Assign order
                            product, // Use fetched Product
                            dto.getQuantity(),
                            dto.getWarehouseId()
                    );
                })
                .collect(Collectors.toList());

        orderItemRepository.saveAll(items); // Save items after mapping
        return savedOrder;
        }
}

