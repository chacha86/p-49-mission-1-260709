public class Calc {

    public static int run(String input) {
        while (input.contains("(")) {
            int startIndex = input.lastIndexOf("(");
            int endIndex = input.indexOf(")", startIndex);

            String inner = input.substring(startIndex + 1, endIndex);
            int innerResult = run(inner);

            if(startIndex > 0 && input.charAt(startIndex - 1) == '-') {
                innerResult *= -1;

                input = input.substring(0, startIndex - 1) + innerResult + input.substring(endIndex + 1);
            } else {
                input = input.substring(0, startIndex) + innerResult + input.substring(endIndex + 1);
            }
        }

        String[] tokens = input.split(" ");

        // 곱셈 먼저
        while (containsMultiply(tokens)) {
            for (int i = 1; i < tokens.length; i+= 2) {
                if (tokens[i].equals("*")) {
                    int left = Integer.parseInt(tokens[i - 1]);
                    int right = Integer.parseInt(tokens[i + 1]);
                    int result = left * right;

                    tokens = replaceTokens(tokens, i - 1, i + 1, result);
                    break;
                }
            }
        }

        // 덧셈과 뺼셈
        int result = Integer.parseInt(tokens[0]);

        for (int i = 1; i < tokens.length; i+= 2) {
            String operator = tokens[i];
            int number = Integer.parseInt(tokens[i + 1]);

            switch (operator) {
                case "+" -> result += number;
                case "-" -> result -= number;
            }
        }

        return result;
    }

    public static boolean containsMultiply(String[] tokens) {
        for (String token : tokens) {
            if (token.equals("*")) {
                return true;
            }
        }

        return false;
    }

    public static String[] replaceTokens(String[] tokens, int startIndex, int endIndex, int result) {
        String[] newTokens = new String[tokens.length - (endIndex - startIndex)];

        int newIndex = 0;

        for (int i = 0; i < startIndex; i++) {
            newTokens[newIndex++] = tokens[i];
        }

        newTokens[newIndex++] = String.valueOf(result);

        for (int i = endIndex + 1; i < tokens.length; i++) {
            newTokens[newIndex++] = tokens[i];
        }

        return newTokens;
    }
}
