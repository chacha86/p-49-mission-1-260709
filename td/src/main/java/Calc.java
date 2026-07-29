public class Calc {
    public static int run(String expr) {
        expr = expr.trim();

        int close = expr.indexOf(')');
        if (close != -1) {
            int open = expr.lastIndexOf('(', close);
            int innerResult = run(expr.substring(open + 1, close));
            String replaced = expr.substring(0, open) + innerResult + expr.substring(close + 1);
            return run(replaced);
        }

        expr = expr.replace(" - ", " + -");

        String[] terms = expr.split(" \\+ ");
        int sum = 0;
        for (String term : terms) {
            sum += multiplyAll(term);
        }
        return sum;
    }

    private static int multiplyAll(String term) {
        String[] factors = term.split(" \\* ");
        int result = 1;
        for (String f : factors) {
            result *= Integer.parseInt(f.trim());
        }
        return result;
        }
}
