package com.back;

public class Calc {

    // int rs = Calc.run("((3 + 5) * 5 + -10) * 10 / 5");

    public static int run(String text) {
        text = text.trim();

        while (text.startsWith("(") && text.endsWith(")")) {
            if (!fullyBracket(text)) {
                break;
            }
            text = text.substring(1, text.length() - 1).trim();
        }

        if (!text.contains("+") && !text.contains("*") && !text.contains("/") &&
                (text.lastIndexOf("-") <= 0)) {
            return Integer.parseInt((text));
        }

        int plusIndex = -1;
        int minusIndex = -1;
        int depth = 0;

        for (int i = text.length() - 1; i >= 0; i--) {
            char c = text.charAt(i);
            if (c == ')') depth++;
            else if (c == '(') depth--;
            else if (depth == 0) {
                if (c == '+') {
                    plusIndex = i;
                    break;
                }
                if (c == '-') {
                    int prevIdx = i - 1;
                    while (prevIdx >= 0 && text.charAt(prevIdx) == ' ') {
                        prevIdx--;
                    }
                    if (prevIdx >= 0) {
                        char prev = text.charAt(prevIdx);
                        if (prev == '+' || prev == '-' || prev == '*' || prev == '/') {
                            continue;
                        }
                    }
                    minusIndex = i;
                    break;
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

                int leftValue = leftText.isEmpty() ? 0 : run(leftText);
                return leftValue - run(rightText);
            }
        }

        int multiplyIndex = -1;
        int divideIndex = -1;
        depth = 0;

        for (int i = text.length() - 1; i >= 0; i--) {
            char c = text.charAt(i);
            if (c == ')') depth++;
            else if (c == '(') depth--;
            else if (depth == 0) {
                if (c == '*') {
                    multiplyIndex = i;
                    break;
                }
                if (c == '/') {
                    divideIndex = i;
                    break;

                }
            }
        }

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

    private static boolean fullyBracket(String text) {
        int depth = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '(') depth++;
            else if(c == ')') depth--;

            if (depth == 0 && i < text.length() - 1) {
                return false;
            }
        }
        return  true;
    }
}