package org.example;

import java.util.ArrayList;
import java.util.List;

public class Calc {

    public static int run(String poly) {
        if(poly.contains("*")) poly = compactMul(poly);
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

    static String compactMul(String poly) {
        String[] arr = poly.split(" ");
        List<String> list = new ArrayList<>();
        int i = 0;
        while(i < arr.length) {
            if(arr[i].equals("*")) {
                int l = Integer.parseInt(list.removeLast());
                int r = Integer.parseInt(arr[i + 1]);
                list.add(String.valueOf(l * r));
                i += 2;
            } else {
                list.add(arr[i]);
                i++;
            }
        }
        return String.join(" ", list);
    }
}
