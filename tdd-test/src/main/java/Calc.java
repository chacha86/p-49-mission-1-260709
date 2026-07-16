public class Calc {
    static int index;
    static String s;

    public static int run(String str) {
        index = 0;
        s = str.replace(" ", "");
        return step3();
    }

    static int step3() {
        int num = step2();

        while (index < s.length()
                && (s.charAt(index) == '+' || s.charAt(index) == '-')) {

            if (s.charAt(index) == '+') {
                index++;
                num += step2();
            } else {
                index++;
                num -= step2();
            }
        }

        return num;
    }

    static int step2() {
        int num = step1();

        while (index < s.length()
                && (s.charAt(index) == '*' || s.charAt(index) == '/')) {

            if (s.charAt(index) == '*') {
                index++;
                num *= step1();
            } else {
                index++;
                num /= step1();
            }
        }

        return num;
    }

    static int step1() {
        int num = 0;

        if (s.charAt(index) == '(') {
            index++;
            num = step3();
            index++;
            return num;
        }
        if (s.charAt(index) == '-') {
            index++;
            return -step1();
        }

        while (index < s.length()
                && Character.isDigit(s.charAt(index))) {

            num = num * 10 + (s.charAt(index) - '0');
            index++;
        }

        return num;
    }
}