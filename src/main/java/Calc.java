import java.io.IOException;
import java.util.Arrays;

public class Calc {
    private String expr; // 계산할 수식 문자열
    private int pos = -1; // 현재 읽고 있는 문자의 위치
    private int ch; // 현재 읽은 문자

    public static void main(String[] args){ }

    // 실행
    public static int run(String expression){
        Calc calc = new Calc();
        return calc.evaluate(expression);
    }

    // 수식 문자열 처리 과정
    public int evaluate(String expr){
        this.expr = expr;
        this.pos = -1;
        nextChar(); // 첫 번째 문자 읽으면서 시작

        int result = parseExpr();

        // 문자를 다 읽었는데도 이상한 문자가 남아있으면 에러
        if(pos < expr.length()){
            throw new RuntimeException("잘못된 수식입니다: " + (char) ch);
        }
        return result;
    }

    // 다음 문자로 이동(공백 스킵)
    private void nextChar(){
        ch = (++pos < expr.length()) ? expr.charAt(pos) : -1;
        // 공백 제거
        while(ch == ' ' || ch == '\t'){ // 현재 읽은 문자가 공백일 경우
            ch = (++pos < expr.length()) ? expr.charAt(pos) : -1; // ch에 다음 문자 대입
        }
    }

    // 현재 문자 확인 후 다음 문자 읽기
    private boolean match(int a){ // char타입을 넣어도 int형으로 자동 형변환 됨
        // 문자를 잘못 읽었거나 파일이 끝나면 pos = -1이므로
        // 매개변수를 int형으로 받아 ch에 -1을 넣을 수 있음(char형은 -1 저장 안됨)
        if(ch == a){
            nextChar();
            return true;
        }
        return false;
    }

    // 덧셈 & 뺄셈 (우선순위 3번)
    private int parseExpr(){
        int result = parseTerm();
        while(true){
            if(match('+')) result += parseTerm();
            else if(match('-')) result -= parseTerm();
            else return result;
        }
    }

    // 곱셈 (우선순위 2번)
    private int parseTerm(){
        int result = parseFactor();
        while(true){
            if(match('*')) result *= parseFactor();
            else return result;
        }
    }

    // 숫자 & 괄호 & 음수 (우선순위 1번)
    private int parseFactor(){
        // 단항연산자 처리 (-3, -(1 + 2), +5)
        if(match('+')) return parseFactor();
        if(match('-')) return -parseFactor();

        int result = 0;

        // 괄호
        if(match('(')){
            result = parseExpr(); // 괄호 안 수식 먼저 계산
            if(!match(')')){
                throw new RuntimeException("닫는 괄호 ')'가 없습니다.");
            }
        }
        // 숫자
        else if(ch >= '0' && ch <= '9'){
            int startPos = this.pos;
            while(ch >= '0' && ch <= '9'){ // 여러 자리 숫자인 경우 계속 다음 문자 읽기
                nextChar();
            }
            result = Integer.parseInt(expr.substring(startPos, this.pos).trim());
        }
        else{
            throw new RuntimeException("알 수 없는 문자입니다: " + (char) ch);
        }
        return result;
    }
}
