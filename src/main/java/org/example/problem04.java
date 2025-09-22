package org.example;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class problem04 {

    public static String largestNumber(List<Integer> nums) {
        Collections.sort(nums);
        Collections.reverse(nums);
        StringBuilder sb = new StringBuilder();
        nums.forEach(sb::append);
        return sb.toString();
    }
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(50, 2, 1, 9);
        System.out.println(largestNumber(nums));
    }

}
