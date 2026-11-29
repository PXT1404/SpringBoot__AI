# Danh Sách Bài Tập Java: Lambda Expression & Stream API

---

## Bài tập 1. Lambda Expression
**Mức độ:** Cơ bản

### Yêu cầu
1. Tạo Functional Interface `Calculator`.
2. Viết Lambda thực hiện phép cộng.
3. Viết Lambda thực hiện phép trừ.
4. Viết Lambda thực hiện phép nhân.
5. Viết Lambda thực hiện phép chia.
6. Sử dụng `Predicate<Integer>` để kiểm tra số chẵn.
7. Sử dụng `Function<String, Integer>` để lấy độ dài chuỗi.
8. Sử dụng `Consumer<String>` để in thông tin.
9. Sử dụng `Supplier<String>` để tạo một thông báo mặc định.

**Mục tiêu:** Hiểu cách Lambda triển khai Functional Interface.

---

## Bài tập 2. Xử lý danh sách số nguyên
**Mức độ:** Cơ bản

### Dữ liệu đầu vào
```java
List<Integer> numbers = List.of(
        10, 25, 30, 45, 50, 60, 75, 80, 90, 100
);
```

### Yêu cầu
1. Lọc các số chẵn.
2. Lọc các số lớn hơn 50.
3. Nhân mỗi phần tử với 2.
4. Sắp xếp tăng dần.
5. Sắp xếp giảm dần.
6. Lấy 3 phần tử đầu tiên.
7. Bỏ qua 3 phần tử đầu tiên.
8. Tính tổng tất cả phần tử.
9. Tính trung bình cộng.
10. Kiểm tra có số nào chia hết cho 7 không.

> **Điều kiện:** Ưu tiên sử dụng Stream API, không sử dụng vòng lặp `for` để xử lý các yêu cầu trên.

---

## Bài tập 3. Quản lý sản phẩm bằng Stream API
**Mức độ:** Trung bình

### Chuẩn bị dữ liệu
* Sử dụng class `Product` đã xây dựng ở phần 4.
* Tạo dữ liệu ít nhất **15 sản phẩm** thuộc **4 danh mục** khác nhau.

### Yêu cầu

#### Nhóm 1: Tìm kiếm và lọc
1. Tìm sản phẩm theo ID.
2. Tìm sản phẩm theo tên, không phân biệt chữ hoa chữ thường.
3. Lấy tất cả sản phẩm còn hàng.
4. Lấy sản phẩm có giá từ 1 triệu đến 10 triệu.
5. Lấy sản phẩm có tồn kho lớn hơn 20.
6. Lấy sản phẩm thuộc danh mục `Electronics`.

#### Nhóm 2: Sắp xếp
1. Sắp xếp sản phẩm theo giá tăng dần.
2. Sắp xếp sản phẩm theo giá giảm dần.
3. Sắp xếp theo tồn kho giảm dần.
4. Lấy 5 sản phẩm có giá cao nhất.

#### Nhóm 3: Thống kê
1. Đếm tổng số sản phẩm.
2. Đếm số sản phẩm còn hàng.
3. Tính tổng số lượng tồn kho.
4. Tính tổng giá trị tồn kho.
5. Tính giá trung bình của các sản phẩm.
6. Tìm sản phẩm có giá cao nhất.
7. Tìm sản phẩm có giá thấp nhất.

#### Nhóm 4: Phân nhóm
1. Nhóm sản phẩm theo danh mục.
2. Đếm số sản phẩm của từng danh mục.
3. Tính tổng tồn kho theo từng danh mục.

**Ví dụ kết quả:**
```text
PRODUCT COUNT BY CATEGORY

Electronics: 5
Fashion: 4
Books: 3
Food: 3
```

---

## Bài tập 4. Xây dựng chức năng tìm kiếm sản phẩm nâng cao
**Mức độ:** Trung bình - Nâng cao

Một hệ thống E-commerce cần hỗ trợ tìm kiếm sản phẩm với nhiều điều kiện.

### Cấu trúc Class
```java
public class ProductSearchCriteria {

    private String keyword;

    private String category;

    private BigDecimal minPrice;

    private BigDecimal maxPrice;

    private Boolean inStock;

}
```

### Yêu cầu
1. Tìm sản phẩm theo `keyword`.
2. Tìm theo danh mục.
3. Lọc theo khoảng giá.
4. Lọc sản phẩm còn hàng.
5. Kết hợp nhiều điều kiện tìm kiếm.
6. Cho phép bỏ qua điều kiện nếu giá trị tương ứng là `null`.
7. Sắp xếp kết quả theo giá.
8. Giới hạn số lượng kết quả trả về.

**Ví dụ điều kiện lọc:**
* **Keyword:** `laptop`
* **Category:** `Electronics`
* **Min Price:** `5.000.000`
* **Max Price:** `30.000.000`
* **In Stock:** `true`
* **Kết quả:** Chỉ trả về các sản phẩm thỏa mãn đồng thời các điều kiện.

### Yêu cầu thiết kế
Tạo một method:
```java
public List<Product> search(ProductSearchCriteria criteria)
```
> Bạn phải tự xây dựng chuỗi xử lý Stream sao cho có thể kết hợp các điều kiện linh hoạt.

---

## Bài tập 5. Thống kê đơn hàng E-commerce
**Mức độ:** Nâng cao

Đây là bài tập hướng tới nghiệp vụ Backend thực tế.

### Cấu trúc Class
```java
public class Order {

    private Long id;

    private Long userId;

    private BigDecimal totalAmount;

    private String status;

    private LocalDateTime createdAt;

}
```

### Các trạng thái đơn hàng
* `PENDING`
* `CONFIRMED`
* `SHIPPING`
* `COMPLETED`
* `CANCELLED`

### Chuẩn bị dữ liệu
Tạo ít nhất **30 đơn hàng** với nhiều trạng thái và người dùng khác nhau.

### Yêu cầu
1. Tìm tất cả đơn hàng của một User.
2. Đếm số đơn hàng theo trạng thái.
3. Tính tổng doanh thu từ đơn hàng `COMPLETED`.
4. Tính doanh thu theo từng User.
5. Tìm 5 đơn hàng có giá trị cao nhất.
6. Tìm đơn hàng mới nhất.
7. Nhóm đơn hàng theo ngày tạo.
8. Thống kê số lượng đơn hàng theo ngày.
9. Tính tổng doanh thu theo ngày.
10. Tìm User có tổng giá trị đơn hàng `COMPLETED` lớn nhất.

> **Lưu ý:** Doanh thu phải loại bỏ các đơn hàng `CANCELLED`, `PENDING`, `CONFIRMED` và `SHIPPING`.  
> *Đây là bài tập rất gần với chức năng Dashboard trong một hệ thống E-commerce thực tế.*