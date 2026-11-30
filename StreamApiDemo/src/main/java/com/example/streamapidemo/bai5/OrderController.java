package com.example.streamapidemo.bai5;

import java.util.List;

public class OrderController {
    public static void main(String[] args) {
        List<Order> orders = OrderData.getSampleOrders();
        OrderService orderService = new OrderService(orders);

        // 1. Tìm tất cả đơn hàng của một User
        System.out.println("=== 1. ĐƠN HÀNG CỦA USER 102 ===");
        orderService.ordersByUser(102L).forEach(System.out::println);

        // 2. Đếm số đơn hàng theo trạng thái
        System.out.println("\n=== 2. SỐ ĐƠN HÀNG THEO TRẠNG THÁI ===");
        orderService.countOrderByStatus().forEach((status, count) ->
                System.out.println("- " + status + ": " + count + " đơn"));

        // 3. Tính tổng doanh thu từ đơn hàng COMPLETED
        System.out.printf("%n=== 3. TỔNG DOANH THU (COMPLETED) ===%n%,.0f VNĐ%n",
                orderService.getTotalCompletedRevenue());

        // 4. Tính doanh thu theo từng User
        System.out.println("\n=== 4. DOANH THU THEO TỪNG USER (COMPLETED) ===");
        orderService.getTotalUserRevenue().forEach((userId, revenue) ->
                System.out.printf("- User %d: %,.0f VNĐ%n", userId, revenue));

        // 5. Tìm 5 đơn hàng có giá trị cao nhất
        System.out.println("\n=== 5. TOP 5 ĐƠN HÀNG GIÁ TRỊ CAO NHẤT ===");
        orderService.top5TotalAmoutMax().forEach(System.out::println);

        // 6. Tìm đơn hàng mới nhất
        System.out.println("\n=== 6. ĐƠN HÀNG MỚI NHẤT ===");
        orderService.getNewestOrder().ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Không có đơn hàng nào")
        );

        // 7. Nhóm đơn hàng theo ngày tạo
        System.out.println("\n=== 7. NHÓM ĐƠN HÀNG THEO NGÀY TẠO ===");
        orderService.groupOrderByDate().forEach((date, orderList) -> {
            System.out.println("Ngày " + date + " (" + orderList.size() + " đơn):");
            orderList.forEach(order -> System.out.println("   + " + order));
        });

        // 8. Thống kê số lượng đơn hàng theo ngày
        System.out.println("\n=== 8. SỐ LƯỢNG ĐƠN HÀNG THEO NGÀY ===");
        orderService.countOrderByDate().forEach((date, count) ->
                System.out.println("- " + date + ": " + count + " đơn"));

        // 9. Tính tổng doanh thu theo ngày
        System.out.println("\n=== 9. TỔNG DOANH THU THEO NGÀY (COMPLETED) ===");
        orderService.getTotalAmountByDate().forEach((date, total) ->
                System.out.printf("- %s: %,.0f VNĐ%n", date, total));

        // 10. Tìm User có tổng giá trị đơn hàng COMPLETED lớn nhất
        System.out.println("\n=== 10. USER CÓ TỔNG ĐƠN HÀNG COMPLETED LỚN NHẤT ===");
        orderService.getUserWithMaxCompletedAmount().ifPresentOrElse(
                entry -> System.out.printf("User ID: %d | Tổng chi tiêu: %,.0f VNĐ%n",
                        entry.getKey(), entry.getValue()),
                () -> System.out.println("Chưa có dữ liệu doanh thu")
        );
    }
}