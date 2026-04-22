package com.bht.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "books")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @Column(name = "ISBN", length = 13)
    private String isbn;

    @Column(name = "BookTitle", length = 255)
    private String bookTitle;

    @Column(name = "Description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "PublishYear")
    private Integer publishYear;

    @Column(name = "Weight")
    private Integer weight;

    @Column(name = "Size", length = 11)
    private String size;

    @Column(name = "PageNumber")
    private Integer pageNumber;

    @Column(name = "Thumbnail", length = 255)
    private String thumbnail;

    @Column(name = "Price")
    private Integer price;

    @Column(name = "QuantitySold")
    private Integer quantitySold;

    @Column(name = "InventoryNumber")
    private Integer inventoryNumber;

    @Column(name = "UpdatedAt")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LanguageID")
    private Language language;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CategoryID")
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PublishID")
    private Publish publish;
}
