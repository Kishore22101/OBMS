package com.obms.controller;

import com.obms.service.BookService;
import com.obms.service.CartService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BookController {

    private final BookService bookService;
    private final CartService cartService;

    public BookController(BookService bookService, CartService cartService) {
        this.bookService = bookService;
        this.cartService = cartService;
    }

    @GetMapping("/books")
    public String books(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("books", bookService.getBooks(q));
        model.addAttribute("query", q == null ? "" : q);
        return "books";
    }

    @PostMapping("/books/{bookId}/add")
    public String addToCart(@PathVariable Long bookId,
                            Authentication authentication,
                            RedirectAttributes redirectAttributes) {
        try {
            cartService.addBook(authentication.getName(), bookId);
            redirectAttributes.addFlashAttribute("success", "Book added to cart");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/books";
    }
}
