package com.bht.bookstore.dto;

import lombok.*;
import java.io.Serializable;

/**
 * DTO đại diện cho một mặt hàng trong giỏ hàng.
 * Được lưu trữ trong HttpSession dưới dạng List<CartItem>.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem implements Serializable {

    private String isbn;
    private String bookTitle;
    private String thumbnail;
    private int price;
    private int amount;

    /**
     * Tính thành tiền cho một item
     */
    public int getSubTotal() {
        return price * amount;
    }
}
