package com.example.milktea.service;

import com.example.milktea.dto.*;
import com.example.milktea.entity.*;
import com.example.milktea.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    // CREATE ORDER
    public Order createOrder(
            OrderRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow();

        Order order = Order.builder()
                .user(user)
                .createdDate(LocalDateTime.now())
                .status("PENDING")
                .totalMoney(BigDecimal.ZERO)
                .build();

        orderRepository.save(order);

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest item : request.getItems()) {

            Product product =
                    productRepository.findById(
                                    item.getProductId())
                            .orElseThrow();

            BigDecimal itemTotal =
                    product.getPrice().multiply(
                            BigDecimal.valueOf(
                                    item.getQuantity()));

            total = total.add(itemTotal);

            OrderItem orderItem =
                    OrderItem.builder()
                            .order(order)
                            .product(product)
                            .quantity(item.getQuantity())
                            .priceBuy(product.getPrice())
                            .build();

            orderItemRepository.save(orderItem);
        }

        order.setTotalMoney(total);

        return orderRepository.save(order);
    }

    // CUSTOMER HISTORY
    public List<Order> getMyOrders(
            Authentication authentication
    ) {

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        return orderRepository.findByUser(user);
    }

    // STAFF / ADMIN
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // UPDATE STATUS
    public Order updateStatus(
            Long id,
            String status
    ) {

        Order order =
                orderRepository.findById(id)
                        .orElseThrow();

        order.setStatus(status);

        return orderRepository.save(order);
    }
}