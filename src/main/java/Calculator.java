public class Calculator {

    static String exp;
    static int index;

    public static int run(String input) {
        exp = input.replace(" ", "");
        index = 0;

        return plusMinus();
    }

    static int plusMinus() {
        int result = multiply();

        while (index < exp.length()) {
            char op = exp.charAt(index);

            if (op != '+' && op != '-') {
                break;
            }

            index++;

            int right = multiply();

            if (op == '+') {
                result = result + right;
            } else {
                result = result - right;
            }
        }

        return result;
    }

    static int multiply() {
        int result = value();

        while (index < exp.length()
                && exp.charAt(index) == '*') {

            index++;

            int right = value();

            result = result * right;
        }

        return result;
    }

    static int value() {

        if (exp.charAt(index) == '-') {
            index++;

            return -value();
        }

        if (exp.charAt(index) == '(') {
            index++;

            int result = plusMinus();

            index++;

            return result;
        }

        return number();
    }

    static int number() {
        int result = 0;

        while (index < exp.length()
                && Character.isDigit(exp.charAt(index))) {

            int num = exp.charAt(index) - '0';

            result = result * 10 + num;

            index++;
        }

        return result;
    }
}