package org.example;

public class Calculator {

    private int pos = 0; // 현재 읽고 있는 위치

    private final String expression; // 계산할 수식 (공백 제거 후 저장)
    private Calculator(String expression) {
        this.expression = expression.replaceAll("\\s+", "");
    }

    public static int run(String expression) {
        return new Calculator(expression).parseExpression();
    }

    // +, - 처리
    private int parseExpression() {
        int result = parseTerm();

        while (pos < expression.length()) {
            char op = expression.charAt(pos);

            if (op != '+' && op != '-') {
                break;
            }

            pos++;

            if (op == '+') {
                result += parseTerm();
            } else {
                result -= parseTerm();
            }
        }

        return result;
    }

    // * 처리
    private int parseTerm() {
        int result = parseFactor();

        while (pos < expression.length()) {
            if (expression.charAt(pos) != '*') {
                break;
            }

            pos++;
            result *= parseFactor();
        }

        return result;
    }

    // 단항 -, 괄호, 숫자 처리
    private int parseFactor() {

        // 음수
        if (peek('-')) {
            pos++;
            return -parseFactor();
        }

        // 괄호
        if (peek('(')) {
            pos++;
            int value = parseExpression();
            pos++;      // ')'
            return value;
        }

        return parseNumber();
    }

    // 숫자 읽기
    private int parseNumber() {
        int start = pos;

        while (pos < expression.length()
                && Character.isDigit(expression.charAt(pos))) {
            pos++;
        }

        return Integer.parseInt(expression.substring(start, pos));
    }

    // 현재 문자가 원하는 문자인지 확인
    private boolean peek(char ch) {
        return pos < expression.length()
                && expression.charAt(pos) == ch;
    }
}