package org.example;

public class Calc {

    public static int run(String expr) {

        expr = stripOuterParentheses(expr);

        if (expr.startsWith("-") && isWrappedWithParentheses(expr.substring(1))) {
            return -run(expr.substring(1));
        }

        int level = 0;
        for (int i = expr.length() - 1; i >= 0; i--) {
            char c = expr.charAt(i);
            if (c == ')') level++;
            else if (c == '(') level--;
            else if (level == 0 && (c == '+' || c == '-')) {
                if (c == '-') {
                    int prevIdx = i - 1;
                    while (prevIdx >= 0 && Character.isWhitespace(expr.charAt(prevIdx))) {
                        prevIdx--;
                    }
                    if (prevIdx < 0 || isOperator(expr.charAt(prevIdx))) {
                        continue;
                    }
                }

                String left = expr.substring(0, i);
                String right = expr.substring(i + 1);

                if (c == '+') return run(left) + run(right);
                else return run(left) - run(right);
            }
        }

        level = 0;
        for (int i = expr.length() - 1; i >= 0; i--) {
            char c = expr.charAt(i);
            if (c == ')') level++;
            else if (c == '(') level--;
            else if (level == 0 && c == '*') {
                String left = expr.substring(0, i);
                String right = expr.substring(i + 1);
                return run(left) * run(right);
            }
        }

        return Integer.parseInt(expr);
    }

    private static String stripOuterParentheses(String expr) {
        expr = expr.trim();
        while (isWrappedWithParentheses(expr)) {
            expr = expr.substring(1, expr.length() - 1).trim();
        }
        return expr;
    }

    private static boolean isWrappedWithParentheses(String expr) {
        if (!expr.startsWith("(") || !expr.endsWith(")")) return false;

        int level = 0;
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == '(') level++;
            else if (c == ')') level--;

            if (level == 0 && i < expr.length() - 1) return false;
        }
        return level == 0;
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*';
    }
}