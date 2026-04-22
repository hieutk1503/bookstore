package com.bht.bookstore.controller;

import com.bht.bookstore.entity.User;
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
public class AuthController {

    private final UserService userService;

    /**
     * Hiển thị trang đăng nhập / đăng ký
     */
    @GetMapping("/sign")
    public String sign() {
        return "sign";
    }

    /**
     * Xử lý đăng nhập
     */
    @PostMapping("/sign-in")
    public String signIn(@RequestParam("username") String username,
                         @RequestParam("password") String password,
                         HttpSession session,
                         RedirectAttributes redirectAttributes) {

        Optional<User> optUser = userService.login(username, password);

        if (optUser.isPresent()) {
            User user = optUser.get();
            // Lưu thông tin vào Session
            session.setAttribute("Username", user.getUsername());
            session.setAttribute("DisplayName",
                (user.getFullname() == null || user.getFullname().isEmpty())
                    ? user.getUsername() : user.getFullname());
            session.setAttribute("Avatar",
                (user.getAvatar() == null || user.getAvatar().isEmpty())
                    ? "/img/user.png" : user.getAvatar());
            session.setAttribute("Role", user.getAccountType().getAccountTypeId());

            return "redirect:/";
        } else {
            redirectAttributes.addFlashAttribute("loginError", "Tên đăng nhập hoặc mật khẩu không hợp lệ!");
            return "redirect:/sign";
        }
    }

    /**
     * Xử lý đăng ký
     */
    @PostMapping("/sign-up")
    public String signUp(@RequestParam("username") String username,
                         @RequestParam("password1") String password1,
                         @RequestParam("password2") String password2,
                         @RequestParam("email") String email,
                         RedirectAttributes redirectAttributes) {

        if (!password1.equals(password2)) {
            redirectAttributes.addFlashAttribute("registerError", "Mật khẩu không khớp!");
            return "redirect:/sign";
        }

        boolean success = userService.register(username, password1, email);
        if (success) {
            redirectAttributes.addFlashAttribute("registerSuccess", "Đăng ký thành công");
        } else {
            redirectAttributes.addFlashAttribute("registerError", "Đăng ký thất bại");
        }
        return "redirect:/sign";
    }

    /**
     * Đăng xuất
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
