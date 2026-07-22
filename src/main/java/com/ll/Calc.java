package com.ll;

public class Calc {
    public static int findLastBinaryPlusOrMinus(String expression){
        int depth = 0;

        for (int i = expression.length() - 1; i >= 0; --i){
            char current = expression.charAt(i);
            if(current == ')'){
                ++depth;
                continue;
            }
            else if(current == '('){
                --depth;
                continue;
            }
            if(depth != 0) {
                continue;
            }
            if(current != '+' && current != '-'){
                continue;
            }

            int leftIndex = i -1;
            while(
                    leftIndex >= 0 &&
                            Character.isWhitespace(expression.charAt(leftIndex))
            ){
                --leftIndex;
            }

            if(leftIndex < 0){
                continue;
            }

            char leftChar = expression.charAt(leftIndex);

            if(
                    leftChar == '+' ||
                            leftChar == '-' ||
                            leftChar == '*'
            ){
                continue;
            }

            return i;
        }

        return -1;
    }

    public static int findLastMultiply(String expression){
        int depth = 0;

        for (int i = expression.length() - 1; i >= 0; --i) {
            char current = expression.charAt(i);
            if (current == ')') {
                ++depth;
                continue;
            }
            else if (current == '(') {
                --depth;
                continue;
            }
            if (depth == 0 && current == '*') {
                return i;
            }

        }
        return -1;
    }

    public static boolean isUnaryParenthesizedExpression(String expression){
        if (expression.length() < 3){
            return false;
        }

        char first = expression.charAt(0);

        if(first != '+' && first != '-'){
            return false;
        }

        return isWrappedByParentheses(expression.substring(1));
    }

    public static boolean isWrappedByParentheses(String expression){
        if (expression.length() < 2) {
            return false;
        }
        if(expression.charAt(0) != '(' || expression.charAt(expression.length() - 1) != ')'){
            return false;
        }

        int depth = 0;
        for(int i = expression.length() - 1; i >= 0; --i){
            char current = expression.charAt(i);
            if(current == ')'){
                ++depth;
            }
            else if(current == '('){
                --depth;
            }
            if(i != 0 && depth == 0){
                return false;
            }
        }

        return depth == 0;
    }

    public static String removeOuterParentheses(String expression){
        while (isWrappedByParentheses(expression)){
            expression = expression.substring(1, expression.length() - 1).trim();
        }
        return expression;
    }

    public static int run(String expression){
        expression = expression.trim();
        expression = removeOuterParentheses(expression);

        int operatorIndex = findLastBinaryPlusOrMinus(expression);

        // +, -가 없다면 다음 우선순위인 *를 찾는다.
        if(operatorIndex == -1){
            operatorIndex = findLastMultiply(expression);
        }

        // 더 이상 연산자가 없으면 term이다.
        if(operatorIndex == -1){
            if(isUnaryParenthesizedExpression(expression)){ // 단항 연산자가 붙은 형태인가?
                char sign = expression.charAt(0);
                String innerExpression = expression.substring(1);

                int value = run(innerExpression);
                if (sign == '-'){
                    return -value;
                }
                return value;
            }

            return Integer.parseInt(expression.trim());
        }

        String leftExpression = expression.substring(0, operatorIndex);
        String rightExpression = expression.substring(operatorIndex + 1);
        char operator = expression.charAt(operatorIndex);

        int leftValue = run(leftExpression);
        int rightValue = run(rightExpression);

        switch (operator){
            case '+':
                return leftValue + rightValue;
            case '-': return leftValue - rightValue;
            case '*': return leftValue * rightValue;
            default :
                throw new IllegalArgumentException(
                    "지원하지 않는 연산자입니다: " + operator
            );
        }
    }
}
