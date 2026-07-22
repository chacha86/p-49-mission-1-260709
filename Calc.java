package org.example;

import java.util.*;

public class Calc {
    public static int run(String str) {
        String[] part = str.split(" ");
        ArrayList<String> list = new ArrayList<>();

        for (int i = 0; i < part.length; i++) {
            if (part[i].equals("*")) {
                int left = Integer.parseInt(list.remove(list.size() - 1));
                int right = Integer.parseInt(part[i + 1]);

                list.add(String.valueOf(left * right));
                i++;
            } else {
                list.add(part[i]);
            }
        }

        int result = Integer.parseInt(list.get(0));

        for (int i = 1; i < list.size(); i += 2) {
            String op = list.get(i);
            int num = Integer.parseInt(list.get(i + 1));

            if (op.equals("-")) {
                result -= num;
            } else {
                result += num;
            }
        }
        return result;
    }
}
