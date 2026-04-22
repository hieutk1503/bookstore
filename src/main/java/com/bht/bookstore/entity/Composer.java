package com.bht.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "composers")
@IdClass(ComposerId.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Composer {

    @Id
    @Column(name = "ISBN", length = 13)
    private String isbn;

    @Id
    @Column(name = "AuthorID")
    private Integer authorId;

    @Column(name = "Note", length = 20)
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ISBN", insertable = false, updatable = false)
    private Book book;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AuthorID", insertable = false, updatable = false)
    private Author author;
}
