package com.bht.bookstore.repository;

import com.bht.bookstore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

    /**
     * Tìm user bằng Username hoặc Phone hoặc Email với trạng thái hoạt động
     */
    Optional<User> findByUsernameAndStatus(String username, Integer status);

    Optional<User> findByPhoneAndStatus(String phone, Integer status);

    Optional<User> findByEmailAndStatus(String email, Integer status);

    /**
     * Kiểm tra username đã tồn tại chưa
     */
    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
