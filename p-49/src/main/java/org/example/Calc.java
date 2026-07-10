package org.example;

public class Calc {

    public static int run(String poly) {
        String[] arr = poly.split(" ");
        int num1 = Integer.parseInt(arr[0]);
        int num2 = Integer.parseInt(arr[2]);
        if(arr[1].equals("+")) return num1 + num2;
        else if(arr[1].equals("-")) return num1 - num2;
        return 0;
    }
}
