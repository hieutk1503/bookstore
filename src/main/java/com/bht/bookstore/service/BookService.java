package com.bht.bookstore.service;

import com.bht.bookstore.entity.Book;
import com.bht.bookstore.entity.Category;
import com.bht.bookstore.entity.Slider;
import com.bht.bookstore.repository.BookRepository;
import com.bht.bookstore.repository.CategoryRepository;
import com.bht.bookstore.repository.SliderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;
    private final SliderRepository sliderRepository;

    /**
     * Lấy 5 sách mới nhất cho trang chủ
     */
    public List<Book> getLatestBooks() {
        return bookRepository.findTop5ByOrderByUpdatedAtDesc();
    }

    /**
     * Lấy tất cả sách
     */
    public List<Book> getAllBooks() {
        return bookRepository.findAllByOrderByUpdatedAtDesc();
    }

    /**
     * Tìm kiếm sách theo từ khóa
     */
    public List<Book> searchBooks(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllBooks();
        }
        return bookRepository.findByBookTitleContainingIgnoreCase(keyword);
    }

    /**
     * Lấy sách theo danh mục
     */
    public List<Book> getBooksByCategory(Integer categoryId) {
        return bookRepository.findByCategoryCategoryId(categoryId);
    }

    /**
     * Lấy chi tiết một cuốn sách theo ISBN
     */
    public Optional<Book> getBookByIsbn(String isbn) {
        return bookRepository.findById(isbn);
    }

    /**
     * Lấy tất cả danh mục
     */
    public List<Category> getAllCategories() {
        return categoryRepository.findAllByOrderByCategoryIdDesc();
    }

    /**
     * Lấy danh mục theo ID
     */
    public Optional<Category> getCategoryById(Integer id) {
        return categoryRepository.findById(id);
    }

    /**
     * Lấy slider đang hoạt động
     */
    public List<Slider> getActiveSliders() {
        return sliderRepository.findByStatus(1);
    }
}
