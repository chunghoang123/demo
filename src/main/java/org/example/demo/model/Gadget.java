package org.example.demo.model;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Gadget {
    private Long id;

    @NotBlank(message = "Tên thiết bị không được để trống")
    @Size(min = 3, max = 100, message = "Độ dài từ 3 đến 100 ký tự")
    private String productName;

    @NotBlank(message = "Hãng sản xuất không được để trống")
    @Pattern(regexp = "^\\S+$", message = "Hãng không được chứa khoảng trắng")
    private String brand;

    @NotNull(message = "Vui lòng nhập số lượng")
    @Min(value = 0, message = "Số lượng phải lớn hơn hoặc bằng 0")
    private Integer stockQuantity;

    private String productImage; // Lưu tên file (ví dụ: iphone15.jpg)
}