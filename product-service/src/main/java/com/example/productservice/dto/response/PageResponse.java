package com.example.productservice.dto.response;

import java.util.List;

public record PageResponse<T>(
        List<T> content,  // Danh sách dữ liệu của trang hiện tại
        int page,   // Trang hiện tại
        int size,   // Số phần tử tối đa trong trang
        long totalElements, // Tống số bản ghi thỏa mãn điều kiện lọc
        int totalPages, // Tổng số trang
        boolean hasNext, // Có trang tiếp theo không
        boolean hasPrevious // Có trang trước không
) {}

