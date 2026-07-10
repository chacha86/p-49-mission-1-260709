package org.example;

import java.util.ArrayList;
import java.util.List;

public class Calc {

    public static int run(String poly) {
        List<String> tokens = tokenize(poly);
        int[] pos = {0};
        return expr(tokens, pos);
    }

    static List<String> tokenize(String poly) {
        String spaced = poly.replace("(", " ( ").replace(")", " ) ");
        List<String> tokens = new ArrayList<>();
        for(String str : spaced.split(" ")) if(!str.isEmpty()) tokens.add(str);
        return tokens;
    }

    static int factor(List<String> tokens, int[] pos) {
        String token = tokens.get(pos[0]);

        if(token.equals("-")) {
            pos[0]++;
            return -factor(tokens, pos);
        }
        if(token.equals("(")) {
            pos[0]++;
            int value = expr(tokens, pos);
            pos[0]++;
            return value;
        }
        pos[0]++;
        return Integer.parseInt(token);
    }

    static int term(List<String> tokens, int[] pos) {
        int value = factor(tokens, pos);

        while(pos[0] < tokens.size() && tokens.get(pos[0]).equals("*")) {
            pos[0]++;
            value *= factor(tokens, pos);
        }

        return value;
    }

    static int expr(List<String> tokens, int[] pos) {
        int value = term(tokens, pos);

        while(pos[0] < tokens.size() && (tokens.get(pos[0]).equals("+") || (tokens.get(pos[0]).equals("-")))) {
            String op = tokens.get(pos[0]);
            pos[0]++;
            int r = term(tokens, pos);
            value = op.equals("+") ? value + r : value - r;
        }

        return value;
    }
}
