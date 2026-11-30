package com.example.streamapidemo.bai4;

import com.example.streamapidemo.ProductData;
import com.example.streamapidemo.dto.Product;

import java.math.BigDecimal;
import java.util.List;

public class ProductController {
    public static void main(String[] args) {
        List<Product> products = ProductData.getSampleProducts();
        ProductService productService = new ProductService(products);

        // TC1: Kết hợp đầy đủ điều kiện (theo đúng ví dụ đề bài)
        // Kỳ vọng: 2 sản phẩm Laptop Dell XPS 13 (25tr) và Laptop Gaming Asus ROG (28.5tr), sắp xếp giá tăng dần
        ProductSearchCriteria tc1 = new ProductSearchCriteria(
                "laptop",
                "Electronics",
                new BigDecimal("5000000"),
                new BigDecimal("30000000"),
                true
        );
        printTestResult("TC1 - Kết hợp đầy đủ điều kiện (Laptop, Electronics, 5tr-30tr, còn hàng)",
                productService.findByKeyword(tc1));

        // TC2: Chỉ tìm theo từ khóa (không phân biệt hoa/thường & khoảng trắng), các điều kiện khác null
        // Kỳ vọng: 2 sản phẩm Laptop (kiểm tra khả năng bỏ qua các điều kiện null mà không bị NullPointerException)
        ProductSearchCriteria tc2 = new ProductSearchCriteria(
                "  LAPTOP ",
                null,
                null,
                null,
                null
        );
        printTestResult("TC2 - Chỉ lọc theo keyword (các trường khác null)",
                productService.findByKeyword(tc2));

        // TC3: Chỉ lọc theo khoảng giá (minPrice = 1.000.000, maxPrice = 3.000.000)
        // Kỳ vọng: 5 sản phẩm (Áo Uniqlo 1.2tr, Sách Harry Potter 1.6tr, Keychron K2 1.85tr, Quần Levi's 1.95tr, Chuột Logitech 2.2tr, Balo 2.7tr -> 6 sản phẩm)
        ProductSearchCriteria tc3 = new ProductSearchCriteria(
                null,
                null,
                new BigDecimal("1000000"),
                new BigDecimal("3000000"),
                null
        );
        printTestResult("TC3 - Chỉ lọc theo khoảng giá 1tr - 3tr",
                productService.findByKeyword(tc3));

        // TC4: Lọc các sản phẩm ĐÃ HẾT HÀNG (inStock = false)
        // Kỳ vọng: 2 sản phẩm (Bàn phím Keychron K2 và Balo Samsonite có stock = 0)
        ProductSearchCriteria tc4 = new ProductSearchCriteria(
                null,
                null,
                null,
                null,
                false
        );
        printTestResult("TC4 - Lọc sản phẩm đã hết hàng (inStock = false)",
                productService.findByKeyword(tc4));

        // TC5: Tất cả tiêu chí đều null (hoặc criteria = null)
        // Kỳ vọng: Trả về tối đa 10 sản phẩm đầu tiên đã sắp xếp theo giá tăng dần
        ProductSearchCriteria tc5 = new ProductSearchCriteria(null, null, null, null, null);
        printTestResult("TC5 - Tất cả tiêu chí đều null (lấy mặc định tối đa 10 SP giá tăng dần)",
                productService.findByKeyword(tc5));

        // TC6: Không có sản phẩm nào thỏa mãn (từ khóa không tồn tại)
        // Kỳ vọng: Danh sách rỗng (0 sản phẩm)
        ProductSearchCriteria tc6 = new ProductSearchCriteria(
                "iPhone 16 Pro Max",
                "Electronics",
                null,
                null,
                true
        );
        printTestResult("TC6 - Không tìm thấy sản phẩm phù hợp",
                productService.findByKeyword(tc6));
    }

    private static void printTestResult(String title, List<Product> results) {
        System.out.println("==================================================");
        System.out.println(title + " -> Tìm thấy: " + results.size() + " sản phẩm");
        if (results.isEmpty()) {
            System.out.println("  (Không có dữ liệu)");
        } else {
            results.forEach(p -> System.out.printf("  - [%d] %s | %s | Giá: %,.0f VNĐ | Tồn: %d%n",
                    p.getId(), p.getName(), p.getCategory(), p.getPrice(), p.getStock()));
        }
    }
}