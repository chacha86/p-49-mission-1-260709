public class Calc {
    private static String[] tokens;
    private static int currentIndex;

    public static int run(String input) {
        currentIndex = 0;
        input = input.replace("(", " ( ");
        input = input.replace(")", " ) ");
        tokens = input.trim().split("\\s+");

        return expression();
    }

    private static int expression() {
        String nextOperator;
        int res = term();

        while (currentIndex + 1 < tokens.length) {
            nextOperator = tokens[currentIndex + 1];

            if (nextOperator.equals("+")) {
                currentIndex += 2;
                res += term();
            } else if (nextOperator.equals("-")) {
                currentIndex += 2;
                res -= term();
            } else if (nextOperator.equals(")")) {
                currentIndex++;
                break;
            }
        }

        return res;
    }

    private static int term() {
        int res = factor();

        if (currentIndex + 1 < tokens.length) {
            String nextOperator = tokens[currentIndex + 1];

            while (nextOperator.equals("*")) {
                currentIndex += 2;
                int nextOperand = factor();
                res *= nextOperand;
                if (currentIndex + 1 < tokens.length) {
                    nextOperator = tokens[currentIndex + 1];
                } else {
                    nextOperator = "";
                }
            }
        }

        return res;
    }

    private static int factor() {
        if (tokens[currentIndex].equals("(")) {
            currentIndex++;
            return expression();
        } else if (tokens[currentIndex].equals("-")) {
            currentIndex++;
            return -factor();
        } else {
            return Integer.parseInt(tokens[currentIndex]);
        }
    }

}

