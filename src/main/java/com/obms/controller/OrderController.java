package com.obms.controller;

import com.obms.model.BookOrder;
import com.obms.repository.BookOrderRepository;
import com.obms.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class OrderController {

    private final OrderService orderService;
    private final BookOrderRepository orderRepository;

    public OrderController(OrderService orderService, BookOrderRepository orderRepository) {
        this.orderService = orderService;
        this.orderRepository = orderRepository;
    }

    @GetMapping("/orders")
    public String orders(Authentication authentication, Model model) {
        model.addAttribute("orders", orderService.findOrdersForUser(authentication.getName()));
        return "orders";
    }

    @GetMapping("/orders/{orderId}")
    public String orderDetail(@PathVariable Long orderId,
                              Authentication authentication,
                              Model model) {
        BookOrder order = orderRepository.findByIdAndUserUsername(orderId, authentication.getName())
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        model.addAttribute("order", order);
        return "order-detail";
    }
}
