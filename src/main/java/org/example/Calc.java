package org.example;


public class Calc {
    public int run(String str) {

        str = str.trim();

        if(str.contains("(")) {
            return calculatorParan(str);
        }

        int last_plus = str.lastIndexOf("+");
        int last_sub = str.lastIndexOf("-");


        if(last_sub == 0) {
            last_sub = -1;
        }

        if(last_sub != -1) {
            String left = str.substring(0, last_sub).trim();
            if(left.endsWith("*") || left.endsWith("+")) {
                last_sub = -1;
            }
        }

        int last_oper = Math.max(last_plus, last_sub);

        if(last_oper != -1) {
            String left = str.substring(0, last_oper).trim();
            String right = str.substring(last_oper+1).trim();

            char operation = str.charAt(last_oper);

            if(operation == '+') {
                return run(left) + run(right);
            }

            return run(left) - run(right);
        }

        if(str.contains("*")) {
            return mul(str);
        }

        return Integer.parseInt(str);
    }

    public int mul(String str) {

        int last_mul = str.lastIndexOf("*");

        String left = str.substring(0, last_mul).trim();
        String right = str.substring(last_mul + 1).trim();

        return run(left) * run(right);

    }

    private int calculatorParan(String expression) {

        int openParen = expression.lastIndexOf("(");
        int closedParen = expression.indexOf(")", openParen);

        String inParen = expression.substring(openParen + 1, closedParen);

        int result = run(inParen);

        String newExpress = expression.substring(0, openParen) + result + expression.substring(closedParen+1);

        return run(newExpress);

    }

}
