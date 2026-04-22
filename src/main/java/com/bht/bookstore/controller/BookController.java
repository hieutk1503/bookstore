package com.bht.bookstore.controller;

import com.bht.bookstore.entity.Book;
import com.bht.bookstore.entity.Category;
import com.bht.bookstore.service.BookService;
import com.bht.bookstore.service.CartService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    private final CartService cartService;

    /**
     * Trang cửa hàng - hiển thị tất cả sách + tìm kiếm
     */
    @GetMapping("/shop")
    public String shop(@RequestParam(value = "keyword", required = false) String keyword,
                       Model model, HttpSession session) {

        List<Book> books;
        if (keyword != null && !keyword.trim().isEmpty()) {
            books = bookService.searchBooks(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            books = bookService.getAllBooks();
        }

        model.addAttribute("books", books);
        model.addAttribute("categories", bookService.getAllCategories());
        model.addAttribute("cartCount", cartService.getCartCount(session));
        model.addAttribute("cartTotal", cartService.calculateTotal(session));

        return "shop";
    }

    /**
     * Trang chi tiết sách
     */
    @GetMapping("/book-details")
    public String bookDetails(@RequestParam("id") String isbn,
                              Model model, HttpSession session) {

        Optional<Book> optBook = bookService.getBookByIsbn(isbn);
        if (optBook.isEmpty()) {
            return "redirect:/shop";
        }

        model.addAttribute("book", optBook.get());
        model.addAttribute("categories", bookService.getAllCategories());
        model.addAttribute("cartCount", cartService.getCartCount(session));
        model.addAttribute("cartTotal", cartService.calculateTotal(session));

        return "book-details";
    }

    /**
     * Trang sách theo danh mục
     */
    @GetMapping("/category-book")
    public String categoryBook(@RequestParam(value = "CategoryID", defaultValue = "1") Integer categoryId,
                               Model model, HttpSession session) {

        List<Book> books = bookService.getBooksByCategory(categoryId);
        Optional<Category> category = bookService.getCategoryById(categoryId);

        model.addAttribute("books", books);
        model.addAttribute("categoryName", category.map(Category::getCategoryName).orElse("Danh mục"));
        model.addAttribute("categories", bookService.getAllCategories());
        model.addAttribute("cartCount", cartService.getCartCount(session));
        model.addAttribute("cartTotal", cartService.calculateTotal(session));

        return "category-book";
    }
}
