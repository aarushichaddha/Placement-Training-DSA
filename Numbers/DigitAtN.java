// You are given a positive integer n. Consider an infinite sequence formed by contatenating all positive integers in increasing order: "12345678910111213141516117......"

// Your task is to find the dighit at the nth position (1-indexed) in this infinite sequence and return it.

// Formula Used :  Number Index = (n-1)/2
//                 Digit Index = (n-1)/Q


package Numbers;

import java.util.*;

public class DigitAtN {

    public static int findNthDigit(int n) {

        long digits = 1;
        long count = 9;
        long start = 1;

        while (n > digits * count) {
            n -= digits * count;
            digits++;
            count *= 10;
            start *= 10;
        }

        long number = start + (n - 1) / digits;

        String str = Long.toString(number);

        return str.charAt((int)((n - 1) % digits)) - '0';
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the position:");
        int n = sc.nextInt();

        int res = findNthDigit(n);

        System.out.println("Digit at position " + n + " is: " + res);

        sc.close();
    }
}