package com.bht.bookstore.service;

import com.bht.bookstore.dto.CartItem;
import com.bht.bookstore.entity.Book;
import com.bht.bookstore.repository.BookRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final BookRepository bookRepository;

    private static final String CART_SESSION_KEY = "cart";

    /**
     * Lấy giỏ hàng từ Session
     */
    @SuppressWarnings("unchecked")
    public List<CartItem> getCartItems(HttpSession session) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    /**
     * Thêm sách vào giỏ hàng
     */
    public void addToCart(HttpSession session, String isbn) {
        List<CartItem> cart = getCartItems(session);

        // Kiểm tra sách đã có trong giỏ chưa
        for (CartItem item : cart) {
            if (item.getIsbn().equals(isbn)) {
                item.setAmount(item.getAmount() + 1);
                session.setAttribute(CART_SESSION_KEY, cart);
                return;
            }
        }

        // Nếu chưa có, thêm mới
        Optional<Book> optBook = bookRepository.findById(isbn);
        if (optBook.isPresent()) {
            Book book = optBook.get();
            CartItem item = new CartItem(
                book.getIsbn(),
                book.getBookTitle(),
                book.getThumbnail(),
                book.getPrice(),
                1
            );
            cart.add(item);
            session.setAttribute(CART_SESSION_KEY, cart);
        }
    }

    /**
     * Cập nhật số lượng sản phẩm trong giỏ hàng
     */
    public void updateCartItem(HttpSession session, String isbn, int amount) {
        if (amount <= 0) {
            removeCartItem(session, isbn);
            return;
        }

        List<CartItem> cart = getCartItems(session);
        for (CartItem item : cart) {
            if (item.getIsbn().equals(isbn)) {
                item.setAmount(amount);
                break;
            }
        }
        session.setAttribute(CART_SESSION_KEY, cart);
    }

    /**
     * Xóa sản phẩm khỏi giỏ hàng
     */
    public void removeCartItem(HttpSession session, String isbn) {
        List<CartItem> cart = getCartItems(session);
        cart.removeIf(item -> item.getIsbn().equals(isbn));
        session.setAttribute(CART_SESSION_KEY, cart);
    }

    /**
     * Tính tổng tiền giỏ hàng
     */
    public int calculateTotal(HttpSession session) {
        List<CartItem> cart = getCartItems(session);
        int total = 0;
        for (CartItem item : cart) {
            total += item.getSubTotal();
        }
        return total;
    }

    /**
     * Đếm số lượng mặt hàng trong giỏ
     */
    public int getCartCount(HttpSession session) {
        return getCartItems(session).size();
    }

    /**
     * Xóa toàn bộ giỏ hàng
     */
    public void clearCart(HttpSession session) {
        session.removeAttribute(CART_SESSION_KEY);
    }
}
