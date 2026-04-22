package com.bht.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "languages")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Language {

    @Id
    @Column(name = "LanguageID", length = 8)
    private String languageId;

    @Column(name = "LanguageName", length = 50)
    private String languageName;
}
