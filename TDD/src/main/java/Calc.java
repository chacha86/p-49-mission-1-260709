public class Calc {
    public static int run(String expr) {
        expr = expr.replace(" ", "");

        if (expr.startsWith("(") && expr.endsWith(")")) { //괄호벗기기

            int dep = 0;
            boolean outer = true;

            for (int i = 0; i < expr.length(); i++) {
                char c = expr.charAt(i);

                if (c == '(') {
                    dep++;
                } else if (c == ')') {
                    dep--;
                }

                if (dep == 0 && i != expr.length() - 1) {
                    outer = false;
                    break;
                }
            }

            if (outer) {
                return run(expr.substring(1, expr.length() - 1));
            }
        }



        int dep = 0;

        for (int i = expr.length() - 1; i >= 0; i--) {
            char c = expr.charAt(i);

            if (c == ')') dep++;
            else if (c == '(') dep--;

            if (dep != 0) continue;


            if (c == '+') {
                String left = expr.substring(0, i);
                String right = expr.substring(i + 1);

                return run(left) + run(right);
            }


            if (c == '-') {
                if (i > 0 &&
                        (Character.isDigit(expr.charAt(i - 1))
                                || expr.charAt(i - 1) == ')')) {

                    String left = expr.substring(0, i);
                    String right = expr.substring(i + 1);

                    return run(left) - run(right);
                }
            }
        }


        dep = 0;

        for (int i = expr.length() - 1; i >= 0; i--) {
            char c = expr.charAt(i);

            if (c == ')') dep++;
            else if (c == '(') dep--;

            if (dep != 0) continue;


            if (c == '*') {
                String left = expr.substring(0, i);
                String right = expr.substring(i + 1);

                return run(left) * run(right);
            }


            if (c == '/') {
                String left = expr.substring(0, i);
                String right = expr.substring(i + 1);

                return run(left) / run(right);
            }
        }


        if (expr.startsWith("-")) { //음수 판별
            return -run(expr.substring(1));
        }


        return Integer.parseInt(expr); //숫자만 남은경우
    }
}

//class Parts {
//    String left;
//    String right;
//
//    Parts(String left, String right){
//        this.left = left;
//        this.right = right;
//    }
//}