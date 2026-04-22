package com.bht.bookstore.controller;

import com.bht.bookstore.service.BookService;
import com.bht.bookstore.service.CartService;
import com.bht.bookstore.service.OrderService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;
    private final OrderService orderService;
    private final BookService bookService;

    /**
     * Hiển thị giỏ hàng
     */
    @GetMapping
    public String viewCart(Model model, HttpSession session) {
        model.addAttribute("cartItems", cartService.getCartItems(session));
        model.addAttribute("cartTotal", cartService.calculateTotal(session));
        model.addAttribute("cartCount", cartService.getCartCount(session));
        model.addAttribute("categories", bookService.getAllCategories());
        return "cart";
    }

    /**
     * Thêm sản phẩm vào giỏ hàng
     */
    @PostMapping("/add")
    public String addToCart(@RequestParam("id") String isbn, HttpSession session) {
        // Cho phép mọi tài khoản đã đăng nhập thêm vào giỏ để kiểm thử luồng mua hàng.
        String username = (String) session.getAttribute("Username");
        if (username != null) {
            cartService.addToCart(session, isbn);
        } else {
            return "redirect:/sign";
        }
        return "redirect:/cart";
    }

    /**
     * Cập nhật số lượng sản phẩm
     */
    @PostMapping("/update")
    public String updateCart(@RequestParam("isbn") String isbn,
                            @RequestParam("amount") int amount,
                            HttpSession session) {
        cartService.updateCartItem(session, isbn, amount);
        return "redirect:/cart";
    }

    /**
     * Xóa sản phẩm khỏi giỏ hàng
     */
    @PostMapping("/remove")
    public String removeFromCart(@RequestParam("id") String isbn, HttpSession session) {
        cartService.removeCartItem(session, isbn);
        return "redirect:/cart";
    }

    /**
     * Tạo đơn hàng (checkout)
     */
    @PostMapping("/checkout")
    public String checkout(HttpSession session, RedirectAttributes redirectAttributes) {
        String username = (String) session.getAttribute("Username");
        if (username == null) {
            return "redirect:/sign";
        }

        boolean success = orderService.createOrder(session, username);
        if (success) {
            redirectAttributes.addFlashAttribute("orderSuccess", "Đặt hàng thành công!");
        } else {
            redirectAttributes.addFlashAttribute("orderError", "Đặt hàng thất bại!");
        }
        return "redirect:/cart";
    }
}
