import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Calc {

    public static int run(String str) {
        List<String> list = Arrays.stream(str.split(" ")).toList();
        return calculate(list);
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
