package org.example;

public class Calc {

    public static int run(String poly) {
        String[] arr = poly.split(" ");
        int num1 = Integer.parseInt(arr[0]);
        int num2 = Integer.parseInt(arr[2]);
        return num1 + num2;
    }
}
