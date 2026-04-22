package com.bht.bookstore.controller;

import com.bht.bookstore.entity.User;
import com.bht.bookstore.service.BookService;
import com.bht.bookstore.service.CartService;
import com.bht.bookstore.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class ProfileController {

    private final UserService userService;
    private final BookService bookService;
    private final CartService cartService;

    /**
     * Hiển thị trang thông tin cá nhân
     */
    @GetMapping("/profile")
    public String profile(Model model, HttpSession session) {
        String username = (String) session.getAttribute("Username");
        if (username == null) {
            return "redirect:/sign";
        }

        Optional<User> optUser = userService.getUserByUsername(username);
        if (optUser.isEmpty()) {
            return "redirect:/sign";
        }

        model.addAttribute("user", optUser.get());
        model.addAttribute("categories", bookService.getAllCategories());
        model.addAttribute("cartCount", cartService.getCartCount(session));
        model.addAttribute("cartTotal", cartService.calculateTotal(session));

        return "profile";
    }

    /**
     * Cập nhật thông tin cá nhân
     */
    @PostMapping("/profile")
    public String updateProfile(@RequestParam("fullname") String fullname,
                                @RequestParam("phone") String phone,
                                @RequestParam("email") String email,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {

        String username = (String) session.getAttribute("Username");
        if (username == null) {
            return "redirect:/sign";
        }

        boolean success = userService.updateProfile(username, fullname, phone, email);
        if (success) {
            redirectAttributes.addFlashAttribute("profileSuccess", "Cập nhật thông tin cá nhân thành công");
            // Cập nhật DisplayName trong session
            session.setAttribute("DisplayName", fullname.isEmpty() ? username : fullname);
        }
        return "redirect:/profile";
    }

    /**
     * Hiển thị trang đổi mật khẩu
     */
    @GetMapping("/change-password")
    public String changePasswordForm(Model model, HttpSession session) {
        String username = (String) session.getAttribute("Username");
        if (username == null) {
            return "redirect:/sign";
        }
        return "change-password";
    }

    /**
     * Xử lý đổi mật khẩu
     */
    @PostMapping("/change-password")
    public String changePassword(@RequestParam("re-pass") String oldPassword,
                                 @RequestParam("pass-1") String newPassword1,
                                 @RequestParam("pass-2") String newPassword2,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {

        String username = (String) session.getAttribute("Username");
        if (username == null) {
            return "redirect:/sign";
        }

        if (!newPassword1.equals(newPassword2) || newPassword1.isEmpty()) {
            redirectAttributes.addFlashAttribute("passwordError", "Mật khẩu không khớp");
            return "redirect:/change-password";
        }

        boolean success = userService.changePassword(username, oldPassword, newPassword1);
        if (success) {
            redirectAttributes.addFlashAttribute("passwordSuccess", "Đổi mật khẩu thành công");
            session.invalidate();
            return "redirect:/sign";
        } else {
            redirectAttributes.addFlashAttribute("passwordError", "Mật khẩu không hợp lệ");
            return "redirect:/change-password";
        }
    }
}
