package tdd;

import java.util.ArrayList;
import java.util.List;

public class Calc {

    public static int run(String input) {
        String formula = input.replaceAll("\\s+", "");

        while (formula.contains(")")) {
            int end = formula.indexOf(")");
            int start = formula.lastIndexOf("(", end);
            String subFormula = formula.substring(start + 1, end);

            int subResult = Calc.run(subFormula);

            formula = formula.substring(0, start) + subResult + formula.substring(end + 1);
        }
        String[] formulaBits = formula.split("(?<=[+\\-*/])|(?=[+\\-*/])");

        List<String> bits = new ArrayList<>();
        for (int i = 0; i < formulaBits.length; i++) {
            if (formulaBits[i].equals("-") && (i == 0 || !formulaBits[i - 1].matches("\\d+"))) {
                bits.add("-" + formulaBits[i + 1]);
                i++;
            } else {
                bits.add(formulaBits[i]);
            }
        }

        List<String> resultMD = new ArrayList<>();
        for(int i = 0; i < bits.size(); i++) {
            String token = bits.get(i);

            if(token.equals("*") || token.equals("/")) {
                int leftNum = Integer.parseInt(resultMD.remove(resultMD.size()-1));
                int rightNum = Integer.parseInt(bits.get(i + 1));

                int afterMD = 0;
                if (token.equals("*")) {
                    afterMD = leftNum * rightNum;
                } else {
                    afterMD = leftNum / rightNum;
                }
                resultMD.add(String.valueOf(afterMD));
                i++;
            }
            else { resultMD.add(token); }
        }

        int result = Integer.parseInt(resultMD.get(0));

        for (int i = 1; i < resultMD.size(); i += 2) {
            String operator = resultMD.get(i);
            int nextNum = Integer.parseInt(resultMD.get(i + 1));

            switch (operator) {
                case "+" -> result += nextNum;
                case "-" -> result -= nextNum;
            }
        }

        return result;
        }
}
