package com.example.streamapidemo.bai2;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(
                10, 25, 30, 45, 50, 60, 75, 80, 90, 100
        );

        System.out.println(numbers);
        List<Integer> evenLList = numbers
                .stream()
                .filter(number -> number%2==0)
                .toList();
        System.out.println(evenLList);

        List<Integer> nhoHon50 = numbers
                .stream()
                .filter(number -> number<50)
                .toList();

        System.out.println(nhoHon50);

        List<Integer> x2 = numbers
                .stream()
                .map(number -> number * 2)
                .toList();
        System.out.println(x2);

        System.out.println(numbers
                .stream()
                .sorted()
                .toList());

        System.out.println(numbers
                .stream()
                .sorted(Comparator.reverseOrder())
                .toList());

        System.out.println(numbers
                .stream()
                .limit(3)
                .toList());

        System.out.println(numbers
                .stream()
                .skip(3)
                .toList());

        System.out.println(numbers
                .stream()
                .reduce(0, Integer::sum));

        Integer sum = numbers
                .stream()
                .reduce(0, Integer::sum);
        System.out.println((double) sum/numbers.size());

        System.out.println(numbers.stream().anyMatch(number -> number%7 ==0));

    }
}
