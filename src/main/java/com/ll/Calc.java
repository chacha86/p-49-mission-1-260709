package com.ll;

public class Calc {
    public static int run(String expression){
        int plusIndex = expression.lastIndexOf("+");
        int minusIndex = expression.lastIndexOf("-");
        int operatorIndex = Math.max(plusIndex, minusIndex);

        // 더 이상 연산자가 없으면 term이다.
        if(operatorIndex == -1){
            return Integer.parseInt(expression.trim());
        }

        String leftExpression = expression.substring(0, operatorIndex);
        String rightTerm = expression.substring(operatorIndex + 1);
        char operator = expression.charAt(operatorIndex);

        int leftValue = run(leftExpression);
        int rightValue = Integer.parseInt(rightTerm.trim());

        switch (operator){
            case '+':
                return leftValue + rightValue;
            case '-': return leftValue - rightValue;
            default :
                throw new IllegalArgumentException(
                    "지원하지 않는 연산자입니다: " + operator
            );
        }
    }
}
