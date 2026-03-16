package com.obms.service;

import com.obms.model.*;
import com.obms.repository.AppUserRepository;
import com.obms.repository.BookOrderRepository;
import com.obms.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class OrderService {

    private final CartService cartService;
    private final AppUserRepository appUserRepository;
    private final BookRepository bookRepository;
    private final BookOrderRepository orderRepository;
    private final PaymentService paymentService;

    public OrderService(CartService cartService,
                        AppUserRepository appUserRepository,
                        BookRepository bookRepository,
                        BookOrderRepository orderRepository,
                        PaymentService paymentService) {
        this.cartService = cartService;
        this.appUserRepository = appUserRepository;
        this.bookRepository = bookRepository;
        this.orderRepository = orderRepository;
        this.paymentService = paymentService;
    }

    public BookOrder checkout(String username, PaymentMethod method, String paymentToken) {
        List<CartItem> items = cartService.getCart(username);
        if (items.isEmpty()) {
            throw new IllegalArgumentException("Your cart is empty");
        }

        AppUser user = appUserRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        BookOrder order = new BookOrder();
        order.setUser(user);

        BigDecimal total = BigDecimal.ZERO;
        for (CartItem cartItem : items) {
            Book book = cartItem.getBook();
            if (cartItem.getQuantity() > book.getStock()) {
                throw new IllegalArgumentException("Insufficient stock for " + book.getTitle());
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setBookTitle(book.getTitle());
            orderItem.setUnitPrice(book.getPrice());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setLineTotal(book.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
            order.addItem(orderItem);

            book.setStock(book.getStock() - cartItem.getQuantity());
            bookRepository.save(book);

            total = total.add(orderItem.getLineTotal());
        }

        order.setTotalAmount(total);
        order.setStatus(OrderStatus.PENDING);
        order = orderRepository.save(order);

        Payment payment = paymentService.processPayment(order, method, paymentToken);
        if (payment.getStatus() == PaymentStatus.SUCCESS) {
            order.setStatus(OrderStatus.PAID);
            cartService.clear(username);
        } else {
            order.setStatus(OrderStatus.FAILED);
        }

        return orderRepository.save(order);
    }

    public List<BookOrder> findOrdersForUser(String username) {
        return orderRepository.findByUserUsernameOrderByCreatedAtDesc(username);
    }
}
