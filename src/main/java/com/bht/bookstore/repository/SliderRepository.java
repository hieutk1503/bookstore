package com.bht.bookstore.repository;

import com.bht.bookstore.entity.Slider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SliderRepository extends JpaRepository<Slider, Integer> {

    /**
     * Lấy slider đang hoạt động (Status = 1)
     */
    List<Slider> findByStatus(Integer status);
}
