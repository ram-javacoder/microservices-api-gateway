package com.example.order_service.controller;

import com.example.order_service.dto.OrderResponseDTO;
import com.example.order_service.dto.ProductDTO;
import com.example.order_service.entity.Order;
import com.example.order_service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private WebClient.Builder webClientBuilder;

    @PostMapping("/placeOrder")
    public Mono<ResponseEntity<OrderResponseDTO>> placeOrder(@RequestBody Order order) {

        return webClientBuilder.build().get().uri("http://localhost:8081/api/product/" + order.getProductId()).retrieve()
                .bodyToMono(ProductDTO.class).map(productDTO -> {
                    OrderResponseDTO orderResponseDTO = new OrderResponseDTO();

                    orderResponseDTO.setProductId(order.getProductId());
                    orderResponseDTO.setQuantity(order.getQuantity());

                    //set Product details

                    orderResponseDTO.setProductName(productDTO.getName());
                    orderResponseDTO.setProductPrice(productDTO.getPrice());
                    orderResponseDTO.setTotalPrice(order.getQuantity() * productDTO.getPrice());

                    //save order detail to DB
                    orderRepository.save(order);
                    orderResponseDTO.setId(order.getId());
                    return ResponseEntity.ok(orderResponseDTO);

                });

    }

    @GetMapping
    public List<Order> getOrders() {
        return orderRepository.findAll();

    }



}
