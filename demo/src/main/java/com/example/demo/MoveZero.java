package com.example.demo;

import java.util.Scanner;

public class MoveZero {
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
        System.out.println("give Number");
        String num = sc.nextLine();

        boolean isNegative = num.startsWith("-");
        if (isNegative) {
            num = num.substring(1); // remove '-'
        }

        char[] arr = num.toCharArray();
        int j = arr.length - 1;

        // move non-zero to end
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] != '0') {
                arr[j--] = arr[i];
            }
        }

        // fill zeros in front
        while (j >= 0) {
            arr[j--] = '0';
        }

        String result = new String(arr);

        // add '-' back
        if (isNegative) {
            result = "-" + result;
        }

        System.out.println(result);
    }
}