package org.example;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class problem03 {

    public static List<BigInteger> Fibonacci() {
        List<BigInteger> fibs = new ArrayList<>();
        fibs.add(BigInteger.ZERO);
        fibs.add(BigInteger.ONE);

        for (int i = 2; i < 100; i++) {
            BigInteger next = fibs.get(i - 1).add(fibs.get(i - 2));
            fibs.add(next);
        }
        return fibs;
    }

    public static void main(String[] args) {
        System.out.println(Fibonacci());

    }
}
