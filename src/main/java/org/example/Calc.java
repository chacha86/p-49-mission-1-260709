package org.example;

public class Calc {
    public static int run(String expression) {
        expression = expression.trim();

        expression = StripOuterPatentheses(expression);

        int pos = findOperatorIndex(expression, " + ");
        if (pos != -1) {
            String left = expression.substring(0, pos);
            String right = expression.substring(pos + 3);
            return run(left) + run(right);
        }

        pos = findOperatorIndex(expression, " - ");
        if (pos != -1) {
            String left = expression.substring(0, pos);
            String right = expression.substring(pos + 3);
            return run(left) - run(right);
        }

        pos = findOperatorIndex(expression, " * ");
        if (pos != -1) {
            String left = expression.substring(0, pos);
            String right = expression.substring(pos + 3);
            return run(left) * run(right);
        }

        if (expression.startsWith("-")) {
            return -1 * run(expression.substring(1));
        }

        return Integer.parseInt(expression);
    }

    public static String StripOuterPatentheses(String expression) {
        while (expression.startsWith("(") && expression.endsWith(")")) {
            int level = 0;
            boolean isPair = true;

            for (int i = 0; i < expression.length(); i++) {
                char c = expression.charAt(i);
                if (c == '(') level++;
                else if (c == ')') level--;

                if (level == 0 && i < expression.length() - 1) {
                    isPair = false;
                    break;
                }
            }

            if (isPair) {
                expression = expression.substring(1, expression.length() - 1).trim();
            }

            else
                break;
        }

        return expression;
    }

    private static int findOperatorIndex(String expression, String target) {
        int level = 0;

        for (int i = expression.length() - 1; i >= 0; i--) {
            char c = expression.charAt(i);

            if (c == ')') level++;
            else if (c == '(') level--;

            if (level == 0 && expression.startsWith(target, i)) {
                return i;
            }
        }

        return -1;
    }
}
