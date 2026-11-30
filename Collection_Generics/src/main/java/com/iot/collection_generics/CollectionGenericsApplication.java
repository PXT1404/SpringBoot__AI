package com.iot.collection_generics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class CollectionGenericsApplication {
    public static double sumNumbers (List<? extends Number> numbers){
        double sum = 0;
        for (Number number : numbers)
            sum += number.doubleValue();

        return sum;
    }

    public static void main(String[] args) {
//        List<Integer>integers = new ArrayList<>();
//        integers.add(1);
//        integers.add(2);
//
//        List<Float>floats = new ArrayList<>();
//        floats.add(1.89F);
//        floats.add(2.11F);
//        System.out.println(sumNumbers(integers));
//        System.out.println(sumNumbers(floats));
//      Bài 1
//        ProductService service = new ProductService();
//
//        // 1 & 2. Tạo danh sách và thêm 5 sản phẩm
//        service.addAll(List.of(
//                new Product(1L, "Ban phim co", 1_200_000, 10),
//                new Product(2L, "Chuot khong day", 450_000, 25),
//                new Product(3L, "Man hinh 27 inch", 4_500_000, 5),
//                new Product(4L, "Tai nghe Bluetooth", 950_000, 15),
//                new Product(200L, "Ghe cong thai hoc", 3_200_000, 8)
//        ));
//
//        // 3. In toàn bộ danh sách
//        System.out.println("=== Danh sach san pham ===");
//        service.getAll().forEach(System.out::println);
//
//        // 4. Tìm sản phẩm theo ID (test với ID >= 128)
//        System.out.println("\nTim ID 200: " + service.findById(200L));
//
//        // 5. Cập nhật giá sản phẩm
//        service.updatePrice(2L, 500_000);
//        System.out.println("Sau cap nhat gia ID 2: " + service.findById(2L));
//
//        // 6. Xóa sản phẩm theo ID
//        System.out.println("Xoa ID 4: " + service.deleteById(4L));
//
//        // 7. Tìm sản phẩm có giá lớn hơn 1.000.000
//        System.out.println("\n=== San pham gia > 1.000.000 ===");
//        service.price1M().forEach(System.out::println);
//
//        // 8. Đếm tổng số sản phẩm
//        System.out.println("\nSo mat hang: " + service.sizeProducts());
////      Bài 2
//        CategoryService categoryService = new CategoryService();
//
//        // Dữ liệu đầu vào có phần tử trùng lặp
//        List<String> rawData = List.of(
//                "Electronics", "Fashion", "Books",
//                "Electronics", "Food", "Fashion"
//        );
//
//        // 1 & 2. Thêm vào HashSet
//        categoryService.add(rawData);
//        System.out.println("Danh muc trong HashSet (khong trung): " + categoryService.getAllCategories());
//
//        // 3. Kiểm tra Electronics
//        System.out.println("Ton tai 'Electronics' khong? " + categoryService.exists("Electronics"));
//
//        // 4. Đếm tổng số danh mục
//        System.out.println("Tong so danh muc: " + categoryService.size());
//
//        // 5. Chuyển thành List<String>
//        List<String> categoryList = categoryService.convertToList();
//        System.out.println("Danh sach dang List: " + categoryList);
//
//        // 6. Sắp xếp bằng TreeSet
//        System.out.println("Danh muc sap xep A-Z (TreeSet): " + categoryService.getSortedCategories());
    }

    
}
