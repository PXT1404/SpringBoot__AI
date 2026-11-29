package com.example.streamapidemo.bai1;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        Calculator cong = (a, b) -> a+b;
        Calculator tru = (a,b) -> a-b;
        Calculator nhan = (a,b) -> a*b;
        Calculator chia = ((a, b) -> a/b);

        System.out.println(cong.calculate(1,-24));
        System.out.println(tru.calculate(1,-8));
        System.out.println(nhan.calculate(0,8));
        System.out.println(chia.calculate(8,2));
//        System.out.println(chia.calculate(8,0));

        // Kiem tra tinh chan le voi Predicate
        Predicate<Integer> isEven = number -> number%2 ==0;
        System.out.println(isEven.test(3));

        // Hien thi do dai chuoi voi Function
        Function<String, Integer> getLength = text -> text.length();
        System.out.println(getLength.apply("Pham Xuan Tien"));

        // Nhap gia tri va thuc hien hanh dong
        Consumer<String> printData = data -> System.out.println(data);
        printData.accept("Hello my friend");

        Supplier<String> getMessage = () -> "Wellcome Project";
        System.out.println(getMessage.get());
    }
}
