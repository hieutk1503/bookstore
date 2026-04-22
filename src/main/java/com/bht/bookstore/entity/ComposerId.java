package com.bht.bookstore.entity;

import lombok.*;
import java.io.Serializable;

/**
 * Composite Primary Key cho bảng composers (ISBN + AuthorID)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComposerId implements Serializable {

    private String isbn;
    private Integer authorId;
}
