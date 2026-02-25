package com.example.OrderService.Service;

import com.example.OrderService.External.CoffeeClient;
import com.example.OrderService.External.CoffeeDTO;
import com.example.OrderService.Entity.Order;
import com.example.OrderService.External.PaymentClient;
import com.example.OrderService.Repository.OrderRepository;
import com.example.OrderService.Entity.OrderRequestEvent;
import com.example.OrderService.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    private final OrderRepository orderRepository;
    private final CoffeeClient coffeeClient;
    private final PaymentClient paymentClient;

    @Transactional
    public Order save(Long userId, Long coffeeId){
        CoffeeDTO coffee = coffeeClient.getCoffeeById(coffeeId);

        Order o = new Order();
        o.setUserId(userId);
        o.setCoffeeId(coffeeId);
        o.setPrice(coffee.getPrice());
        o.setOrderTime(LocalDateTime.now());
        o.setStatus("PENDING_PAYMENT");
        // Save first so the order gets a database-generated ID before calling payment service
        Order savedOrder = orderRepository.save(o);
        log.info("Order {} created with status PENDING_PAYMENT for user {}", savedOrder.getId(), userId);
        ResponseEntity<String> paymentResponse = paymentClient.initiatePayment(savedOrder.getId(), savedOrder.getPrice());
        String razorpayOrderId = paymentResponse.getBody();
        savedOrder.setRazorpayOrderId(razorpayOrderId);
        log.info("Payment initiated for order {}, razorpayOrderId: {}", savedOrder.getId(), razorpayOrderId);
        return orderRepository.save(savedOrder);
    }

    public List<Order> getAllOrder(){
        return (List<Order>) orderRepository.findAll();
    }

    public Order getOrderById(Long id){
        return orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));
    }

    public List<Order> getOrderByUserId(Long userId){
        return orderRepository.findByUserId(userId);
    }

    public void deleteOrder(Long id){
        orderRepository.deleteById(id);
    }
}
