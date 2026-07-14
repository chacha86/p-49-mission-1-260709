import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.StringTokenizer;

public class Calc {

    static int run(String a) {
        LinkedList<Token> tokens = toTokenList(a);
        int[] index = {0};             // 재귀 호출끼리 "어디까지 읽었는지" 공유하는 화이트보드
        return calculate(tokens, index);
    }

    static int calculate(LinkedList<Token> tokens, int[] index) {
        Deque<Integer> stack = new ArrayDeque<>();
        char currentOp = '+';
        boolean negative = false;        // 부호 전용 변수 (currentOp랑 별개)
        boolean expectOperator = false;  // 지금 연산자 자리인지, 값 자리인지

        while (index[0] < tokens.size()) {
            Token token = tokens.get(index[0]);

            if (token.getType() == TokenType.NUMBER) {
                int value = negative ? -token.getNum() : token.getNum();
                applyOp(stack, currentOp, value);
                negative = false;
                expectOperator = true;
                index[0]++;
            } else if (token.getOperator() == '(') {
                index[0]++;                               // '(' 건너뛰고
                int innerResult = calculate(tokens, index); // 괄호 안쪽은 재귀로 통째로 계산
                if (negative) innerResult = -innerResult;
                applyOp(stack, currentOp, innerResult);
                negative = false;
                expectOperator = true;
            } else if (token.getOperator() == ')') {
                index[0]++;                               // ')' 건너뛰고
                break;                                     // 이번 재귀 레벨은 여기서 끝
            } else if (!expectOperator && token.getOperator() == '-') {
                negative = !negative;    // 값 자리에서 '-' 나옴 = 진짜 연산자 아니라 부호
                index[0]++;
            } else {
                currentOp = token.getOperator();
                expectOperator = false;
                index[0]++;
            }
        }

        int result = 0;
        for (int n : stack) {
            result += n;
        }
        return result;
    }

    //계산식 중복으로 인한 매서드 작성
    static void applyOp(Deque<Integer> stack, char op, int value){
        switch(op) {
            case '+' -> stack.push(value);
            case '-' -> stack.push(-value);
            case '*' -> stack.push(stack.pop() * value);
            case '/' -> stack.push(stack.pop() / value);
        }
    }


    public static LinkedList<Token> toTokenList(String a){
        //붙어있으면 판단하기 힘드니 '(' 에 해당하는건 양옆에 공백 추가
        //String 은 불변이라 항상 변수에 다시 담아줘야함
        //변수명은 같지만 힙메모리에 저장된 주소는 다르다
        a = a.replace("(", " ( ");
        a = a.replace(")", " ) ");

        StringTokenizer st = new StringTokenizer(a);
        LinkedList<Token> token = new LinkedList<>();
        while (st.hasMoreTokens()) {
            String piece = st.nextToken();       // 분리된 문자열 따로 저장
            char charValue = piece.charAt(0);

            //문자열이 숫자인지 판단
            if (Character.isDigit(charValue)) {
                int num = Integer.parseInt(piece);   // 문자열 전체를 숫자로 변환
                token.add(new Token(num));           // 숫자 토큰 생성
            }else if(charValue == '-' && piece.length() > 1) {
                int num = Integer.parseInt(piece);
                token.add(new Token(num));
            }
            else {
                token.add(new Token(charValue));         // 연산자 토큰 생성
            }
        }
        return token;
    }
}
