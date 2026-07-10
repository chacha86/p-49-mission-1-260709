import java.util.LinkedList;
import java.util.StringTokenizer;

public class Calc {
    static void main() {
        new Calc().run("1 2 2 31 1");


    }
    int run(String a) {
        StringTokenizer st = new StringTokenizer(a);
        LinkedList<Token> token = new LinkedList<>();
        while (st.hasMoreTokens()) {
            String piece = st.nextToken();       // 분리된 문자열 따로 저장
            char first = piece.charAt(0);        // 첫 글자만 판별용으로 확인

            //문자열이 숫자인지 판단
            if (Character.isDigit(first)) {
                int num = Integer.parseInt(piece);   // 문자열 전체를 숫자로 변환
                token.add(new Token(num, ' '));      // Token 객체로 만들어서 추가
            } else {
                token.add(new Token(0, first));      // 연산자는 char로 Token 객체 만들어서 추가
            }
        }
        System.out.println(token);
        return 1;

    }


}
