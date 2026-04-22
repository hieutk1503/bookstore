package com.bht.bookstore.service;

import com.bht.bookstore.entity.AccountType;
import com.bht.bookstore.entity.User;
import com.bht.bookstore.repository.AccountTypeRepository;
import com.bht.bookstore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final AccountTypeRepository accountTypeRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Đăng nhập: kiểm tra username/phone/email + password + status = 1
     */
    public Optional<User> login(String usernameOrPhoneOrEmail, String password) {
        // Thử tìm bằng Username
        Optional<User> user = userRepository.findByUsernameAndStatus(usernameOrPhoneOrEmail, 1);
        if (isPasswordValid(user, password)) return user;

        // Thử tìm bằng Phone
        user = userRepository.findByPhoneAndStatus(usernameOrPhoneOrEmail, 1);
        if (isPasswordValid(user, password)) return user;

        // Thử tìm bằng Email
        user = userRepository.findByEmailAndStatus(usernameOrPhoneOrEmail, 1);
        if (isPasswordValid(user, password)) return user;

        return Optional.empty();
    }

    /**
     * Đăng ký tài khoản mới (AccountTypeID = 3: Thành viên)
     */
    public boolean register(String username, String password, String email) {
        // Kiểm tra username đã tồn tại
        if (userRepository.existsByUsername(username) || userRepository.existsByEmail(email)) {
            return false;
        }

        // Lấy AccountType "Thành viên" (ID = 3)
        AccountType memberType = accountTypeRepository.findById(3).orElse(null);
        if (memberType == null) return false;

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setFullname("");
        user.setPhone("");
        user.setEmail(email);
        user.setAvatar("");
        user.setMoney(0);
        user.setStatus(1);
        user.setCreatedAt(LocalDateTime.now());
        user.setAccountType(memberType);

        try {
            userRepository.save(user);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Lấy thông tin User theo username
     */
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findById(username);
    }

    /**
     * Cập nhật thông tin cá nhân
     */
    public boolean updateProfile(String username, String fullname, String phone, String email) {
        Optional<User> optUser = userRepository.findById(username);
        if (optUser.isEmpty()) return false;

        User user = optUser.get();
        user.setFullname(fullname);
        user.setPhone(phone);
        user.setEmail(email);
        userRepository.save(user);
        return true;
    }

    /**
     * Đổi mật khẩu
     */
    public boolean changePassword(String username, String oldPassword, String newPassword) {
        Optional<User> optUser = userRepository.findById(username);
        if (optUser.isEmpty()) return false;

        User user = optUser.get();
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            return false;
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        return true;
    }

    private boolean isPasswordValid(Optional<User> optUser, String rawPassword) {
        if (optUser.isEmpty()) {
            return false;
        }

        User user = optUser.get();
        String storedPassword = user.getPassword();
        if (passwordEncoder.matches(rawPassword, storedPassword)) {
            return true;
        }

        // Hỗ trợ tài khoản cũ đang lưu plain-text, sau đó tự động nâng cấp lên hash.
        if (rawPassword.equals(storedPassword)) {
            user.setPassword(passwordEncoder.encode(rawPassword));
            userRepository.save(user);
            return true;
        }

        return false;
    }
}
