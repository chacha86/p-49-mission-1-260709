package org.example;

import java.util.StringTokenizer;

public class Calc {
    public static int run(String input_str) {
        // 필요없는 공백 전부 제거.
        String trimmed_str = input_str.replace(" ", "");
        return new Parser(trimmed_str).parse();
    }

    private static class Parser {
        // public:
        public int parse() { return expression(); }

        // private:
        private final StringTokenizer tokens;
        private String current_token;

        private Parser(String input) {
            // StringTokenizer의 생성자에 기호를 구분자로 넣어주고, 기호도 토큰으로 받을 수 있게 true.
            this.tokens = new StringTokenizer(input, "+-*()", true);
            nextToken();
        }
        private void nextToken() {
            current_token = tokens.hasMoreTokens() ? tokens.nextToken() : null;
        }

        // Level 1 재귀
        private int expression() {
            int result = term(); // Level 2 result
            while(current_token != null &&
                    (current_token.equals("+") || current_token.equals("-"))) {
                String op = current_token;
                nextToken();
                if (op.equals("+")) result += term(); // 결과 더하기
                else result -= term(); // 결과 빼기
            }
            return result;
        }
        // Level 2 재귀
        private int term() {
            int result = factor(); // Level 3 result
            while(current_token != null && current_token.equals("*")) {
                nextToken();
                result *= factor(); // 결과 곱하기
            }
            return result;
        }
        // Level 3 재귀
        private int factor() {
            boolean is_negative = false;
            if (current_token != null && current_token.equals("-")) {
                nextToken();
                is_negative = true;
            }
            int val = primary(); // Level 4 result
            return is_negative ? -val : val;
        }
        // Level 4 재귀
        private int primary() {
            if (current_token == null)
                throw new IllegalArgumentException("식이 올바르지 않음.");

            if (current_token.equals("(")) {
                nextToken();
                int result = expression(); // Level 1 result
                if (current_token != null && current_token.equals(")"))
                    nextToken();
                return result;
            } else {
                int val = Integer.parseInt(current_token);
                nextToken();
                return val;
            }
        }
    }
}
