package com.bht.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "sliders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Slider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SliderID")
    private Integer sliderId;

    @Column(name = "SliderName", length = 255)
    private String sliderName;

    @Column(name = "Description", length = 255)
    private String description;

    @Column(name = "Thumbnail", length = 255)
    private String thumbnail;

    @Column(name = "Status")
    private Integer status;
}
