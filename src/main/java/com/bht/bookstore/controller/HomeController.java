package com.bht.bookstore.controller;

import com.bht.bookstore.service.BookService;
import com.bht.bookstore.service.CartService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final BookService bookService;
    private final CartService cartService;

    @GetMapping("/")
    public String index(Model model, HttpSession session) {
        model.addAttribute("sliders", bookService.getActiveSliders());
        model.addAttribute("latestBooks", bookService.getLatestBooks());
        model.addAttribute("categories", bookService.getAllCategories());

        // Thông tin giỏ hàng cho header
        model.addAttribute("cartCount", cartService.getCartCount(session));
        model.addAttribute("cartTotal", cartService.calculateTotal(session));

        return "index";
    }
}
