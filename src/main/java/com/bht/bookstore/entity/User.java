package com.bht.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @Column(name = "Username", length = 64)
    private String username;

    @Column(name = "Password", length = 64, nullable = false)
    private String password;

    @Column(name = "Fullname", length = 64)
    private String fullname;

    @Column(name = "Phone", length = 11)
    private String phone;

    @Column(name = "Email", length = 64, nullable = false)
    private String email;

    @Column(name = "Avatar", length = 255)
    private String avatar;

    @Column(name = "Money")
    private Integer money = 0;

    @Column(name = "Status")
    private Integer status = 1;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AccountTypeID", nullable = false)
    private AccountType accountType;
}
