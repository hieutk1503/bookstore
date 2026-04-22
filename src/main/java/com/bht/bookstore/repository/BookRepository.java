package com.bht.bookstore.repository;

import com.bht.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, String> {

    /**
     * Lấy sách mới nhất (sắp xếp theo UpdatedAt giảm dần)
     */
    List<Book> findTop5ByOrderByUpdatedAtDesc();

    /**
     * Tìm kiếm sách theo tên (LIKE %keyword%)
     */
    List<Book> findByBookTitleContainingIgnoreCase(String keyword);

    /**
     * Lọc sách theo danh mục
     */
    List<Book> findByCategoryCategoryId(Integer categoryId);

    /**
     * Lấy tất cả sách, sắp xếp theo ngày cập nhật
     */
    List<Book> findAllByOrderByUpdatedAtDesc();
}
