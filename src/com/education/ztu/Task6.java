package com.education.ztu;

import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Stream;

public class Task6 {
    public static void main(String[] args) {
        Integer[] nums = {1,3,10,15,2,9,4};
        Optional<Integer> maxNum = Stream.of(nums)
            .max(Comparator.comparing(num -> num));
        System.out.println(maxNum.orElse(null) != null ? "максимальне число: " + maxNum.get() : "Числа відсутні");
    }
}
