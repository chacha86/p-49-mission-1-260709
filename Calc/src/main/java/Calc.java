import java.util.LinkedList;
import java.util.StringTokenizer;

public class Calc {

    static int run(String a) {
        LinkedList<Token> tokens = toTokenList(a);
        for(int i = 0; i <tokens.size(); i++){
            if(tokens.get(i).getType() == TokenType.NUMBER){

            }
        }
        System.out.println(tokens);
        return 1;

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
            System.out.println("피스 화긴 : " + piece);
            char charValue = piece.charAt(0);

            //문자열이 숫자인지 판단
            if (Character.isDigit(charValue)) {
                int num = Integer.parseInt(piece);   // 문자열 전체를 숫자로 변환
                token.add(new Token(num));           // 숫자 토큰 생성
            } else {
                token.add(new Token(charValue));         // 연산자 토큰 생성
            }
        }
        return token;
    }
}
