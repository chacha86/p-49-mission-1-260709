import java.util.ArrayList;

public class Calc {

    public static int run(String str) {
        // 모든 공백 제거
        str = str.replaceAll(" ", "");

        // 괄호 먼저 처리
        while (str.contains("(")) {
            int rightIdx = str.indexOf(")");
            int leftIdx = str.lastIndexOf("(", rightIdx);

            // 괄호 내부 식 계산
            String innerExpr = str.substring(leftIdx + 1, rightIdx);

            // 재귀적 호출
            int innerResult = run(innerExpr);

            // (괄호) 영역을 계산 결과 값으로 대체
            str = str.substring(0, leftIdx) + innerResult + str.substring(rightIdx + 1);
        }


        // 숫자(num) 리스트
        ArrayList<Integer> numList = new ArrayList<>();

        // 연산자(operator) 리스트
        ArrayList<Character> opList = new ArrayList<>();

        // 숫자 임시 저장 StringBuilder
        StringBuilder numTemp = new StringBuilder();

        // 부호 변수
        int sign = 1;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isDigit(ch)) {
                numTemp.append(ch);
            } else if (ch == '+' || ch == '*' || ch == '-') {
                // 이전까지 모은 숫자가 있다면 부호(sign)와 결합하여 리스트에 추가
                if (!numTemp.isEmpty()) {
                    numList.add(Integer.parseInt(numTemp.toString()) * sign);
                    sign = 1;
                    numTemp = new StringBuilder();
                }

                // 식의 시작이거나, 이전 문자가 연산자인 경우 '-' 연산자를 부호(sign)로 판단
                if (ch == '-' && (i == 0 || str.charAt(i - 1) == '*' || str.charAt(i - 1) == '+' || str.charAt(i - 1) == '-')) {
                    sign = -1;
                } else {
                    // 그 외의 경우 연산자 리스트에 추가
                    opList.add(ch);
                }
            }
        }

        // 남은 마지막 숫자 저장
        if (!numTemp.isEmpty()) {
            numList.add(Integer.parseInt(numTemp.toString()) * sign);
        }

        if (numList.isEmpty()) return 0;

        // 곱셈 연산 우선 처리
        for (int i = 0; i < opList.size(); i++) {
            if (opList.get(i) == '*') {
                int leftNum = numList.get(i);
                int rightNum = numList.get(i + 1);

                numList.set(i, leftNum * rightNum);
                numList.remove(i + 1);
                opList.remove(i);
                i--;
            }
        }

        // 곱셈이 반영된 최종 numList의 첫 번째 값 먼저 저장
        int result = numList.getFirst();

        // 덧셈, 뺄셈 연산 처리
        for (int i = 0; i < opList.size(); i++) {
            char operator = opList.get(i);
            if (operator == '+') {
                result += numList.get(i + 1);
            } else if (operator == '-') {
                result -= numList.get(i + 1);
            }
        }

        return result;
    }

}