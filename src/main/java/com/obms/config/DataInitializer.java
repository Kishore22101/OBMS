package com.obms.config;

import com.obms.model.AppUser;
import com.obms.model.Book;
import com.obms.model.Role;
import com.obms.repository.AppUserRepository;
import com.obms.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedData(AppUserRepository userRepository,
                               BookRepository bookRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByUsername("admin")) {
                AppUser admin = new AppUser();
                admin.setUsername("admin");
                admin.setEmail("admin@obms.local");
                admin.setPassword(passwordEncoder.encode("Admin@123"));
                admin.setRole(Role.ADMIN);
                userRepository.save(admin);
            }

            if (!bookRepository.findAll().isEmpty()) {
                return;
            }

            Book b1 = new Book();
            b1.setTitle("Clean Code");
            b1.setAuthor("Robert C. Martin");
            b1.setIsbn("9780132350884");
            b1.setPrice(new BigDecimal("799.00"));
            b1.setStock(15);
            b1.setCategory("Software Engineering");
            b1.setDescription("A handbook of agile software craftsmanship.");
            b1.setCoverImageUrl("https://images-na.ssl-images-amazon.com/images/P/0132350882.01.L.jpg");

            Book b2 = new Book();
            b2.setTitle("Effective Java");
            b2.setAuthor("Joshua Bloch");
            b2.setIsbn("9780134685991");
            b2.setPrice(new BigDecimal("899.00"));
            b2.setStock(10);
            b2.setCategory("Java");
            b2.setDescription("Best practices for the Java platform.");
            b2.setCoverImageUrl("https://images-na.ssl-images-amazon.com/images/P/0134685997.01.L.jpg");

            Book b3 = new Book();
            b3.setTitle("Spring in Action");
            b3.setAuthor("Craig Walls");
            b3.setIsbn("9781617297571");
            b3.setPrice(new BigDecimal("999.00"));
            b3.setStock(12);
            b3.setCategory("Spring");
            b3.setDescription("Comprehensive guide to Spring ecosystem.");
            b3.setCoverImageUrl("https://images-na.ssl-images-amazon.com/images/P/1617297577.01.L.jpg");

            bookRepository.saveAll(List.of(b1, b2, b3));
        };
    }
}
