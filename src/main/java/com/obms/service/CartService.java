package com.obms.service;

import com.obms.model.AppUser;
import com.obms.model.Book;
import com.obms.model.CartItem;
import com.obms.repository.AppUserRepository;
import com.obms.repository.BookRepository;
import com.obms.repository.CartItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final AppUserRepository appUserRepository;
    private final BookRepository bookRepository;

    public CartService(CartItemRepository cartItemRepository,
                       AppUserRepository appUserRepository,
                       BookRepository bookRepository) {
        this.cartItemRepository = cartItemRepository;
        this.appUserRepository = appUserRepository;
        this.bookRepository = bookRepository;
    }

    public List<CartItem> getCart(String username) {
        return cartItemRepository.findByUserUsername(username);
    }

    public void addBook(String username, Long bookId) {
        AppUser user = appUserRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));

        CartItem item = cartItemRepository.findByUserUsernameAndBookId(username, bookId)
                .orElseGet(() -> {
                    CartItem cartItem = new CartItem();
                    cartItem.setUser(user);
                    cartItem.setBook(book);
                    cartItem.setQuantity(0);
                    return cartItem;
                });

        int nextQty = item.getQuantity() + 1;
        if (nextQty > book.getStock()) {
            throw new IllegalArgumentException("Insufficient stock for " + book.getTitle());
        }
        item.setQuantity(nextQty);
        cartItemRepository.save(item);
    }

    public void updateQuantity(Long itemId, Integer quantity, String username) {
        CartItem item = cartItemRepository.findByIdAndUserUsername(itemId, username)
                .orElseThrow(() -> new IllegalArgumentException("Cart item not found"));

        if (quantity <= 0) {
            cartItemRepository.delete(item);
            return;
        }

        if (quantity > item.getBook().getStock()) {
            throw new IllegalArgumentException("Requested quantity exceeds stock");
        }

        item.setQuantity(quantity);
        cartItemRepository.save(item);
    }

    public void remove(Long itemId, String username) {
        CartItem item = cartItemRepository.findByIdAndUserUsername(itemId, username)
                .orElseThrow(() -> new IllegalArgumentException("Cart item not found"));
        cartItemRepository.delete(item);
    }

    public BigDecimal total(String username) {
        return getCart(username).stream()
                .map(i -> i.getBook().getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void clear(String username) {
        cartItemRepository.deleteByUserUsername(username);
    }
}
