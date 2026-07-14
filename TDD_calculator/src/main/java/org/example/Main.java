package org.example;

public class Main {
    static void main() {
        Calc calc = new Calc();
        System.out.println(calc.run("123 + 2341 + 234"));
        System.out.println(calc.run("23 + 234 * 2"));
        System.out.println(calc.run("(23 + 234) * 2"));
    }
}
