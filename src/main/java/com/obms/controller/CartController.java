package com.obms.controller;

import com.obms.model.BookOrder;
import com.obms.model.OrderStatus;
import com.obms.model.PaymentMethod;
import com.obms.service.CartService;
import com.obms.service.OrderService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CartController {

    private final CartService cartService;
    private final OrderService orderService;

    public CartController(CartService cartService, OrderService orderService) {
        this.cartService = cartService;
        this.orderService = orderService;
    }

    @GetMapping("/cart")
    public String cart(Authentication authentication, Model model) {
        String username = authentication.getName();
        model.addAttribute("items", cartService.getCart(username));
        model.addAttribute("total", cartService.total(username));
        model.addAttribute("checkoutForm", new CheckoutForm());
        model.addAttribute("methods", PaymentMethod.values());
        return "cart";
    }

    @PostMapping("/cart/{itemId}/qty")
    public String updateQuantity(@PathVariable Long itemId,
                                 Integer quantity,
                                 Authentication authentication,
                                 RedirectAttributes redirectAttributes) {
        try {
            if (quantity == null) {
                throw new IllegalArgumentException("Quantity is required");
            }
            cartService.updateQuantity(itemId, quantity, authentication.getName());
            redirectAttributes.addFlashAttribute("success", "Cart updated");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/cart";
    }

    @PostMapping("/cart/{itemId}/remove")
    public String remove(@PathVariable Long itemId,
                         Authentication authentication,
                         RedirectAttributes redirectAttributes) {
        cartService.remove(itemId, authentication.getName());
        redirectAttributes.addFlashAttribute("success", "Item removed");
        return "redirect:/cart";
    }

    @PostMapping("/cart/checkout")
    public String checkout(@Valid @ModelAttribute CheckoutForm checkoutForm,
                           Authentication authentication,
                           RedirectAttributes redirectAttributes) {
        try {
            PaymentMethod method = PaymentMethod.valueOf(checkoutForm.getPaymentMethod());
            BookOrder order = orderService.checkout(authentication.getName(), method, checkoutForm.getPaymentToken());
            if (order.getStatus() == OrderStatus.PAID) {
                redirectAttributes.addFlashAttribute("success", "Payment successful. Order #" + order.getId());
            } else {
                redirectAttributes.addFlashAttribute("error", "Payment failed. Please try again.");
            }
            return "redirect:/orders";
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/cart";
        }
    }

    public static class CheckoutForm {
        @NotBlank
        private String paymentMethod;

        @NotBlank
        private String paymentToken;

        public String getPaymentMethod() {
            return paymentMethod;
        }

        public void setPaymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
        }

        public String getPaymentToken() {
            return paymentToken;
        }

        public void setPaymentToken(String paymentToken) {
            this.paymentToken = paymentToken;
        }
    }
}
