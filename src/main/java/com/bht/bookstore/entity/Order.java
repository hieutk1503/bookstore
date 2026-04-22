package com.bht.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @Column(name = "OrderID", length = 10)
    private String orderId;

    @Column(name = "TotalMoney")
    private Integer totalMoney;

    @Column(name = "TotalRevenue")
    private Integer totalRevenue;

    @Column(name = "Status")
    private Integer status;

    @Column(name = "PaymentDate")
    private LocalDateTime paymentDate;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Username", nullable = false)
    private User user;
}
