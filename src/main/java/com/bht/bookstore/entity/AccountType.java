package com.bht.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "account_types")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountType {

    @Id
    @Column(name = "AccountTypeID")
    private Integer accountTypeId;

    @Column(name = "AccountTypeName", length = 25, nullable = false)
    private String accountTypeName;
}
