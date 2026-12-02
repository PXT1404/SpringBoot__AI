package com.iot.exception_optional.bai4;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrderServiceTestRunner {

    private static void runTest(String testName, Runnable action) {
        System.out.println("=== " + testName + " ===");
        try {
            action.run();
            System.out.println("Result: PASSED (no exception)");
        } catch (Exception ex) {
            System.out.println("Result: Caught [" + ex.getClass().getSimpleName() + "] -> " + ex.getMessage());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        OrderService orderService = new OrderService();

        // TC1: Don hang hop le nhieu item -> total = 120000*2 + 95000*3 = 525000
        runTest("TC1: Valid order with multiple items", () -> {
            Order order = new Order();
            order.setItems(List.of(
                    new OrderItem("ESP32-D0WD-V3", 2, new BigDecimal("120000")),
                    new OrderItem("STM32F103C8T6", 3, new BigDecimal("95000"))
            ));
            orderService.process(order);
            System.out.println("Calculated total: " + order.getTotal());
        });

        // TC2: Don hang hop le co item null xen ke -> bo qua item null, tinh item hop le
        runTest("TC2: Valid order containing a null item", () -> {
            List<OrderItem> items = new ArrayList<>();
            items.add(null);
            items.add(new OrderItem("LEFOO RS485 Sensor", 1, new BigDecimal("450000")));

            Order order = new Order();
            order.setItems(items);
            orderService.process(order);
            System.out.println("Calculated total: " + order.getTotal());
        });

        // TC3: Order la null -> InvalidOrderException
        runTest("TC3: Null order", () -> orderService.process(null));

        // TC4: Danh sach items la null -> InvalidOrderException
        runTest("TC4: Null items list", () -> {
            Order order = new Order();
            order.setItems(null);
            orderService.process(order);
        });

        // TC5: Danh sach items rong -> InvalidOrderException
        runTest("TC5: Empty items list", () -> {
            Order order = new Order();
            order.setItems(Collections.emptyList());
            orderService.process(order);
        });

        // TC6: Item co quantity = 0 -> InvalidOrderException
        runTest("TC6: Item with zero quantity", () -> {
            Order order = new Order();
            order.setItems(List.of(
                    new OrderItem("ESP32-D0WD-V3", 0, new BigDecimal("120000"))
            ));
            orderService.process(order);
        });

        // TC7: Item co quantity am (-2) -> InvalidOrderException
        runTest("TC7: Item with negative quantity", () -> {
            Order order = new Order();
            order.setItems(List.of(
                    new OrderItem("ESP32-D0WD-V3", -2, new BigDecimal("120000"))
            ));
            orderService.process(order);
        });

        // TC8: Item co price la null -> InvalidOrderException
        runTest("TC8: Item with null price", () -> {
            Order order = new Order();
            order.setItems(List.of(
                    new OrderItem("ESP32-D0WD-V3", 1, null)
            ));
            orderService.process(order);
        });

        // TC9: Item co price = 0 -> total = 0 -> InvalidOrderException
        runTest("TC9: Item with zero price (total = 0)", () -> {
            Order order = new Order();
            order.setItems(List.of(
                    new OrderItem("Sample Board", 2, BigDecimal.ZERO)
            ));
            orderService.process(order);
        });
    }
}