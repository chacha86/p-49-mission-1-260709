package com.ll;

public class Calc {
    public static int findLastBinaryPlusOrMinus(String expression){
        for (int i = expression.length() - 1; i >= 0; --i){
            char current = expression.charAt(i);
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

    public static int run(String expression){
        int operatorIndex = findLastBinaryPlusOrMinus(expression);

        // +, -가 없다면 다음 우선순위인 *를 찾는다.
        if(operatorIndex == -1){
            int multipleIndex = expression.lastIndexOf("*");
            operatorIndex = multipleIndex;
        }

        // 더 이상 연산자가 없으면 term이다.
        if(operatorIndex == -1){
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
