import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Calc {

    public static int run(String str) {
        String result = parentheses(str);
        return Integer.parseInt(result);
    }

    public static String parentheses(String str) {
        int count = 0;
        int openIndex = -1;
        boolean has = false;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == '(' && openIndex == -1) {
                openIndex = i;
                count = 1;
                has = true;
            } else if (c == '(') {
                count++;
                has = true;
            } else if (c == ')') {
                count--;
                if (count == 0) {
                    String remove = parentheses(str.substring(openIndex+1, i));
                    String newSTR = str.substring(0, openIndex) + remove + str.substring(i+1, str.length());
                    return parentheses(newSTR);
                }
            }

        }

        if (!has) {
            List<String> list = Arrays.stream(str.split(" ")).toList();
            int result = calculate(list);
            return String.valueOf(result);
        }
        throw new IllegalArgumentException("괄호의 짝이 맞지 않습니다.");
    }

    public static int calculate(List<String> list) {

        for (int i = list.size()-1; i >= 0; i--) {
            String s = list.get(i);

            if (s.equals("+")) {
                List<String> left = list.subList(0, i);
                List<String> right = list.subList(i+1, list.size());
                return calculate(left) + calculate(right);
            } else if (s.equals("-")) {
                List<String> left = list.subList(0, i);
                List<String> right = list.subList(i+1, list.size());
                return calculate(left) - calculate(right);
            }
        }
        return multiply(list);
    }

    public static int multiply(List<String> list) {
        int num1 = Integer.parseInt(list.getFirst());
        if (list.size() == 1) {
            return num1;
        } else {
            List<String> right = list.subList(2, list.size());
            return num1 * multiply(right);
        }
    }
}
