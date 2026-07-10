package org.example;

public class Calc {

    public static int run(String poly) {
        String[] arr = poly.split(" ");
        for(String s : arr) System.out.println(s);
        int i = 1;
        int num = Integer.parseInt(arr[0]);
        while(i < arr.length) {
            if(arr[i].equals("+")) {
                num += Integer.parseInt(arr[i+1]);
                i += 2;
            } else if(arr[i].equals("-")) {
                num -= Integer.parseInt(arr[i+1]);
                i += 2;
            } else if(arr[i].equals("*")) {
                num *= Integer.parseInt(arr[i+1]);
                i += 2;
            }
            else i++;
        }
        return num;
    }
}
