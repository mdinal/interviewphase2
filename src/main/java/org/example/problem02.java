package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class problem02 {

    public static List<Object> combine(List<?> a, List<?> b) {
        List<Object> out = new ArrayList<>(a.size() + b.size());
        int i = 0, j = 0;
        while (i < a.size() || j < b.size()) {
            if (i < a.size()) out.add(a.get(i++));
            if (j < b.size()) out.add(b.get(j++));
        }
        return out;
    }

    public static void main(String[] args) {
        List<String> letters = Arrays.asList("a", "b", "c");
        List<Integer> numbers = Arrays.asList(1, 2, 3);
        System.out.println(combine(letters, numbers));
    }
}
