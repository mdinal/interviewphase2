package org.example;

import java.util.Arrays;
import java.util.List;

public class problem01 {

    public static int sumFor(List<Integer> numbers) {
        int sum = 0;
        for (int n : numbers) sum += n;
        return sum;
    }

    public static int sumLoop(List<Integer> numbers) {
        int i = 0;
        int sum = 0;
        while (i < numbers.size()) {
            sum += numbers.get(i);
            i++;
        }
        return sum;
    }

    public static int sumRecursion(List<Integer> numbers) {
        return sumRecursion(numbers, 0);
    }

    public static int sumRecursion(List<Integer> numbers, int idx) {
        if (idx == numbers.size()) {
            return 0;
        }
        return numbers.get(idx) + sumRecursion(numbers, idx + 1);
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        System.out.println(sumFor(numbers));
        System.out.println(sumLoop(numbers));
        System.out.println(sumRecursion(numbers));


    }
}
