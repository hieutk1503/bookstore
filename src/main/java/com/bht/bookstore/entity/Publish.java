package com.bht.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "publishes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Publish {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PublishID")
    private Integer publishId;

    @Column(name = "PublishName", length = 64)
    private String publishName;

    @Column(name = "Phone", length = 11)
    private String phone;

    @Column(name = "Address", length = 255)
    private String address;

    @Column(name = "Fax", length = 11)
    private String fax;
}
