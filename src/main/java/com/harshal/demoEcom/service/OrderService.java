package com.harshal.demoEcom.service;
import com.harshal.demoEcom.dto.OrderItemRequest;
import com.harshal.demoEcom.model.Order;
import com.harshal.demoEcom.model.OrderItem;
import com.harshal.demoEcom.model.Product;
import com.harshal.demoEcom.model.User;
import com.harshal.demoEcom.repository.OrderRepository;
import com.harshal.demoEcom.repository.ProductRepository;
import com.harshal.demoEcom.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Transactional
    public Order placeOrder(String username, List<OrderItemRequest> itemRequests) {
        if (itemRequests == null || itemRequests.isEmpty()) {
            throw new RuntimeException("Order must contain at least one product");
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());

        double totalAmount = 0.0;

        for (OrderItemRequest req : itemRequests) {
            Product product = productRepository.findById(req.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found with ID: " + req.getProductId()));

            if (product.getStockQuantity() < req.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }

            // Deduct purchased stock
            product.setStockQuantity(product.getStockQuantity() - req.getQuantity());
            productRepository.save(product);

            // Create OrderItem entry
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(req.getQuantity());
            orderItem.setPriceAtPurchase(product.getPrice());

            order.getItems().add(orderItem);
            totalAmount += product.getPrice() * req.getQuantity();
        }

        order.setTotalAmount(totalAmount);
        return orderRepository.save(order);
    }

    public List<Order> getMyOrders(String username) {
        return orderRepository.findByUserUsername(username);
    }
}