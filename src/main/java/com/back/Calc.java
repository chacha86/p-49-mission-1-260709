package com.back;

public class Calc {

    // int rs = Calc.run("((3 + 5) * 5 + -10) * 10 / 5");

    public static int run(String text) {
        text = text.trim();

        if (!text.contains("+") && !text.contains("*") && !text.contains("/") &&
                (text.lastIndexOf("-") <= 0)) {
            return Integer.parseInt((text));
        }

        int plusIndex = text.lastIndexOf("+");
        int minusIndex = -1;

        for (int i = text.length() - 1; i >= 0; i--){
            if (text.charAt(i) == '-') {
                if(i > 0) {
                    int prevIdx = i - 1;
                    while(prevIdx >= 0 && text.charAt(prevIdx) == ' ') {
                        prevIdx--;}
                    if (prevIdx >= 0) {
                        char prev = text.charAt(prevIdx);
                        if (prev !='+' && prev != '-' && prev != '*' && prev != '/') {
                            minusIndex = i;
                            break;
                    }

                    }
                }
            }
        }

        if (plusIndex != -1 || minusIndex != -1) {
            if(plusIndex > minusIndex) {
                String leftText = text.substring(0, plusIndex).trim();
                String rightText = text.substring(plusIndex + 1).trim();
                return run(leftText) + run(rightText);

            } else {
                String leftText = text.substring(0, minusIndex).trim();
                String rightText = text.substring(minusIndex + 1).trim();
                return run(leftText) - run(rightText);
            }
        }

        int multiplyIndex = text.lastIndexOf("*");
        int divideIndex = text.lastIndexOf("/");

        if (multiplyIndex != -1 || divideIndex != -1) {
            if (multiplyIndex > divideIndex) {
                String leftText = text.substring(0, multiplyIndex).trim();
                String rightText = text.substring(multiplyIndex + 1).trim();
                return run(leftText) * run(rightText);

            } else {
                String leftText = text.substring(0, divideIndex).trim();
                String rightText = text.substring(divideIndex + 1).trim();
                return run(leftText) / run(rightText);
            }

        }
        return Integer.parseInt(text);
    }
}