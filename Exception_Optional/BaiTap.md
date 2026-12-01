# Danh Sách Bài Tập Thực Hành Java

---

## Bài tập 1. Xử lý Exception cơ bản
* **Mức độ:** Cơ bản
* **Đề bài:** Viết chương trình máy tính đơn giản.

### Yêu cầu:
1. Tạo method `divide(int a, int b)`.
2. Không cho phép chia cho 0.
3. Phát sinh `ArithmeticException` nếu mẫu số bằng 0.
4. Sử dụng `try-catch` để xử lý lỗi.
5. Sử dụng `finally` để in thông báo kết thúc.
6. Phân biệt lỗi **Checked Exception** và **Unchecked Exception** qua ví dụ đọc file.

### Ví dụ:
```java
divide(10, 2); // 5
divide(10, 0); // ArithmeticException
```

---

## Bài tập 2. Xây dựng Custom Exception
* **Mức độ:** Cơ bản - Trung bình
* **Đề bài:** Tạo hệ thống quản lý tài khoản ngân hàng.

### Cấu trúc Class `BankAccount`:
```java
public class BankAccount {
    private Long id;
    private BigDecimal balance;
}
```

### Yêu cầu:
1. Tạo tài khoản.
2. Nạp tiền.
3. Rút tiền.
4. Không cho phép nạp số tiền âm hoặc bằng 0.
5. Không cho phép rút số tiền âm hoặc bằng 0.
6. Không cho phép rút tiền vượt số dư.
7. Tạo `InsufficientBalanceException`.
8. Tạo `InvalidAmountException`.

### Ví dụ:
```java
account.deposit(new BigDecimal("1000000"));
account.withdraw(new BigDecimal("500000"));
```
> **Lưu ý:** Nếu rút 2 triệu khi chỉ có 1 triệu, chương trình phải phát sinh `InsufficientBalanceException`.

---

## Bài tập 3. Optional trong Product Service
* **Mức độ:** Trung bình
* **Đề bài:** Sử dụng class `Product` để thực hành với `Optional`.

### Yêu cầu:
1. Viết method `findById()` trả về `Optional<Product>`.
2. Tìm sản phẩm có ID tồn tại.
3. Tìm sản phẩm không tồn tại.
4. Sử dụng `ifPresent()` để in tên sản phẩm.
5. Sử dụng `orElse()` để trả về một tên mặc định.
6. Sử dụng `orElseGet()` để tạo dữ liệu mặc định.
7. Sử dụng `orElseThrow()` để phát sinh `ProductNotFoundException`.
8. Sử dụng `map()` để chuyển `Product` thành `String` chứa tên sản phẩm.
9. Sử dụng `filter()` để chỉ lấy sản phẩm còn hàng.

> **Mục tiêu:** Không sử dụng `null` làm kết quả trả về cho các method tìm kiếm.

---

## Bài tập 4. Refactor Code thành Clean Code
* **Mức độ:** Trung bình - Nâng cao
* **Đề bài:** Cho đoạn code sau và thực hiện tối ưu hóa:

```java
public class OrderService {

    public void process(Order o) {

        if (o != null) {

            if (o.getItems() != null) {

                if (o.getItems().size() > 0) {

                    double t = 0;

                    for (OrderItem i : o.getItems()) {

                        t += i.getPrice() * i.getQuantity();
                    }

                    if (t > 0) {

                        o.setTotal(t);

                        System.out.println("SUCCESS");
                    }
                }
            }
        }
    }
}
```

### Yêu cầu:
1. Đặt lại tên biến có ý nghĩa.
2. Tách các method theo trách nhiệm (Single Responsibility).
3. Thay thế `double` bằng `BigDecimal`.
4. Sử dụng Stream API nếu phù hợp.
5. Xử lý các trường hợp dữ liệu `null`.
6. Tạo Custom Exception nếu dữ liệu đơn hàng không hợp lệ.
7. Viết lại code để người khác có thể hiểu nghiệp vụ mà không cần đọc từng dòng.

> **Mục tiêu:** Học cách refactor code thay vì chỉ viết code mới.

---

## Bài tập 5. Xây dựng Order Service hoàn chỉnh
* **Mức độ:** Nâng cao
* **Ghi chú:** *Đây là bài tập quan trọng nhất của hôm nay.*

### Cấu trúc thư mục & Class:
```text
src/
├── model/
│   ├── Product
│   ├── Order
│   ├── OrderItem
│   └── User
├── service/
│   ├── ProductService
│   └── OrderService
└── exception/
    ├── ProductNotFoundException
    ├── InsufficientStockException
    ├── OrderNotFoundException
    └── InvalidOrderException
```

### Yêu cầu nghiệp vụ:

#### 1. Tạo đơn hàng
* Người dùng phải tồn tại.
* Đơn hàng phải có ít nhất một sản phẩm.
* Sản phẩm phải tồn tại.
* Số lượng đặt mua phải lớn hơn 0.
* Tồn kho phải đủ.

#### 2. Tính tổng tiền
* Công thức: $\text{Total Amount} = \sum (\text{Product Price} \times \text{Quantity})$
* Sử dụng kiểu dữ liệu `BigDecimal`.

#### 3. Tìm kiếm đơn hàng
* Tìm theo ID.
* Nếu không tìm thấy, phát sinh `OrderNotFoundException`.

#### 4. Hủy đơn hàng
* Không cho phép hủy đơn đã hoàn thành (`COMPLETED`).
* Không cho phép hủy đơn đã bị hủy (`CANCELLED`).
* Khi hủy đơn, hoàn lại số lượng tồn kho theo chính sách nghiệp vụ.

#### 5. Xử lý ngoại lệ
* Phải có Custom Exception tương ứng với từng lỗi nghiệp vụ.

#### 6. Clean Code
* Không viết toàn bộ nghiệp vụ trong một method.
* Không sử dụng Magic Number.
* Sử dụng `Enum` cho trạng thái đơn hàng.
* Tách biệt rõ ràng giữa `Model` và `Service`.
* Tên biến và method phải thể hiện đúng ý nghĩa.

#### 7. Kiểm thử (Test Cases)
Tự tạo ít nhất **10 tình huống kiểm thử**, bao gồm:

| STT | Tình huống | Kết quả mong đợi |
| :---: | :--- | :--- |
| 1 | Tạo đơn hàng hợp lệ | Thành công |
| 2 | Không có sản phẩm | `InvalidOrderException` |
| 3 | Sản phẩm không tồn tại | `ProductNotFoundException` |
| 4 | Số lượng bằng 0 | `IllegalArgumentException` hoặc lỗi nghiệp vụ phù hợp |
| 5 | Số lượng âm | Lỗi nghiệp vụ |
| 6 | Không đủ tồn kho | `InsufficientStockException` |
| 7 | Tìm đơn hàng không tồn tại | `OrderNotFoundException` |
| 8 | Hủy đơn `PENDING` | Thành công theo chính sách |
| 9 | Hủy đơn `COMPLETED` | Từ chối |
| 10 | Hủy đơn đã `CANCELLED` | Từ chối |