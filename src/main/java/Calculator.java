public class Calculator {

    public int plus(int num1, int num2) {
        return num1 + num2;
    }

    public int minus(int num1, int num2) {
        return num1 - num2;
    }

    public int multiply(int num1, int num2) {
        return num1 * num2;
    }

    public int divide(int num1, int num2) {
        return num1 / num2;
    }
    // calculate: 문자열 하나로 받아서 계산
    public int cal(String expression) {
        String[] tokens = expression.split(" "); // "1 + 4" -> ["1", "+", "4"]
        int num1 = Integer.parseInt(tokens[0]);
        String op = tokens[1]; // + - * / 기능들
        int num2 = Integer.parseInt(tokens[2]);

        switch (op) {
            case "+": return plus(num1, num2);
            case "-": return minus(num1, num2);
            case "*": return multiply(num1, num2);
            case "/": return divide(num1, num2);
            default: throw new IllegalArgumentException("알 수 없는 연산자: " + op);
        }
    }
    // culMulti : 10-10-10-10 여러개
    public int calMulti(String expression) {
        String[] tokens = expression.split(" ");
        // "10 - 10 - 10 - 10"

        int num1 = Integer.parseInt(tokens[0]);  // num1 = 10 (시작값)

        for (int i = 1; i < tokens.length; i = i + 2) {
            String op = tokens[i];
            int nuextNum = Integer.parseInt(tokens[i + 1]);

            switch (op) {
                case "+": num1 = plus(num1, nuextNum); break;      // return → num1=..., break로 교체
                case "-": num1 = minus(num1, nuextNum); break;
                case "*": num1 = multiply(num1, nuextNum); break;
                case "/": num1 = divide(num1, nuextNum); break;
              }
        }

        return num1;  // 반복문 끝난 후, 최종 결과를 여기서 한 번만 반환
    }
    // culMulti : 10*10-10/10 여러개 * / 우선순위
    public int calMultiPrioty(String expression) {

    }
}

//tdd 구현단계에서 최소한의 노력
