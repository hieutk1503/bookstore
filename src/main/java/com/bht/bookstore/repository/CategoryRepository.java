package com.bht.bookstore.repository;

import com.bht.bookstore.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {

    /**
     * Lấy danh mục sắp xếp theo ID giảm dần (dùng cho footer)
     */
    List<Category> findAllByOrderByCategoryIdDesc();
}
