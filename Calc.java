package org.example;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calc {

    public static int run(String expression) {

        // 수식 공백 제거
        expression = expression.replaceAll("\\s+", "");
        if (expression.isEmpty()) return 0;

        // 최외곽 괄호 앞 마이너스 처리
        if (expression.startsWith("-(") && expression.endsWith(")")) {
            try {
                return -1 * run(expression.substring(1));
            } catch (Exception _) { }
        }

        // 최외곽 괄호 제거
        if (expression.startsWith("(") && expression.endsWith(")")) {
            String stripped = expression.substring(1, expression.length() - 1);
            try {
                return run(stripped);
            } catch (Exception _) { }
        }

        // 후순위 연산자 위치 탐색
        int splitIdx = findSplitIndex(expression);

        if (splitIdx != -1) {
            String left = expression.substring(0, splitIdx);
            String right = expression.substring(splitIdx + 1);
            char op = expression.charAt(splitIdx);

            if (op == '+') return run(left) + run(right);
            if (op == '-') return run(left) - run(right);
            if (op == '*') return run(left) * run(right);
            if (op == '/') return run(left) / run(right);

        }

        return Integer.parseInt(expression);

    }

    //연산 후순위 연산자 인덱스 탐색
    private static int findSplitIndex(String expression) {
        int idx = findRegexOutsideBrackets(expression, "(?<=[\\d)])[+-]");
        if (idx != -1) return idx;

        return findRegexOutsideBrackets(expression, "[*/]");
    }

    // 괄호 밖 연산자 정규식 인덱스 탐색(괄호 중첩 최대 3중)
    private static int findRegexOutsideBrackets(String expression, String regex) {
        Pattern pattern = Pattern.compile(regex + "(?=(?:[^()]*|\\((?:[^()]*|\\([^()]*\\))*\\))*$)");
        Matcher matcher = pattern.matcher(expression);

        int lastIdx = -1;
        while (matcher.find()) {
            lastIdx = matcher.start();
        }
        return lastIdx;
    }

}
