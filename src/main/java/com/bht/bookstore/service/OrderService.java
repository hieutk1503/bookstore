package com.bht.bookstore.service;

import com.bht.bookstore.dto.CartItem;
import com.bht.bookstore.entity.Book;
import com.bht.bookstore.entity.Order;
import com.bht.bookstore.entity.OrderDetail;
import com.bht.bookstore.entity.User;
import com.bht.bookstore.repository.BookRepository;
import com.bht.bookstore.repository.OrderDetailRepository;
import com.bht.bookstore.repository.OrderRepository;
import com.bht.bookstore.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final CartService cartService;

    /**
     * Tạo mã đơn hàng: "BHT" + 7 chữ số ngẫu nhiên
     */
    private String generateOrderId() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder("BHT");
        for (int i = 0; i < 7; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    /**
     * Tạo đơn hàng từ giỏ hàng trong Session
     */
    @Transactional
    public boolean createOrder(HttpSession session, String username) {
        List<CartItem> cartItems = cartService.getCartItems(session);

        if (cartItems.isEmpty()) {
            return false;
        }

        Optional<User> optUser = userRepository.findById(username);
        if (optUser.isEmpty()) {
            return false;
        }

        // Kiểm tra tồn kho trước khi tạo đơn.
        for (CartItem item : cartItems) {
            Optional<Book> optBook = bookRepository.findById(item.getIsbn());
            if (optBook.isEmpty()) {
                return false;
            }
            Book book = optBook.get();
            if (book.getInventoryNumber() == null || book.getInventoryNumber() < item.getAmount()) {
                return false;
            }
        }

        // Tính tổng tiền
        int totalMoney = 0;
        for (CartItem item : cartItems) {
            totalMoney += item.getPrice() * item.getAmount();
        }

        // Tạo Order
        String orderId = generateOrderId();
        Order order = new Order();
        order.setOrderId(orderId);
        order.setTotalMoney(totalMoney);
        order.setTotalRevenue(totalMoney);
        order.setStatus(0); // Chưa thanh toán
        order.setPaymentDate(null);
        order.setCreatedAt(LocalDateTime.now());
        order.setUser(optUser.get());
        orderRepository.save(order);

        // Tạo Order Details
        for (CartItem item : cartItems) {
            Optional<Book> optBook = bookRepository.findById(item.getIsbn());
            if (optBook.isPresent()) {
                Book book = optBook.get();
                OrderDetail detail = new OrderDetail();
                detail.setAmount(item.getAmount());
                detail.setBook(book);
                detail.setOrder(order);
                orderDetailRepository.save(detail);

                int currentInventory = book.getInventoryNumber() == null ? 0 : book.getInventoryNumber();
                int currentSold = book.getQuantitySold() == null ? 0 : book.getQuantitySold();
                book.setInventoryNumber(currentInventory - item.getAmount());
                book.setQuantitySold(currentSold + item.getAmount());
                bookRepository.save(book);
            }
        }

        // Xóa giỏ hàng
        cartService.clearCart(session);

        return true;
    }
}
