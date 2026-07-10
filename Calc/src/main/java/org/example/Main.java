package org.example;

import java.util.StringTokenizer;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        String str1 = "다람 무지";

        StringTokenizer tozer1 = new StringTokenizer(str1);

        System.out.println(str1);
        //제대로 안뜸
        System.out.println(tozer1);
        // 공백 기준으로 문자 자눔 위 글자는 공백 하나 문자 2개로 나눠서 2출력
        System.out.println("남은 토큰 수 : " + tozer1.countTokens());

        System.out.println("=================================================");
        String str2 = "다라 킹, 무지";
        //str2를기준으로 2번쨰 인자를 기준으로 자른다
        //단 "_," 이렇게 되어있을시 "_,"를 자르는게 아닌 "_"와 ","를 기준으로 자른다.
        StringTokenizer tozer2 = new StringTokenizer(str2, ",");

        System.out.println("남은 토큰 수 : " + tozer2.countTokens());
        //남은 토큰 순서대로 String 타입으로 반환
        System.out.println(tozer2.nextToken());
        //Object 타입으로 반환(int없으면 이걸로 도배할 예정)
        System.out.println(tozer2.nextElement());
        //순서대로 토큰 다쓰면 0 임
        System.out.println("남은 토큰 수 : " + tozer2.countTokens());
        //뒤에 남은거 있으면 true없으면 false
        System.out.println(tozer2.hasMoreElements());

        System.out.println("=================================================");
        String str3 = "다람쥐_나무가_다섯게";
        //3번째 인자는 구분자를 포함할것인지 아닌지를 정한다.
        //ture포함, false미포함
        StringTokenizer tozer3 = new StringTokenizer(str3, "_", true);
        System.out.println("남은 토큰은 : " + tozer3.countTokens());
        System.out.println(tozer3.nextToken());
        System.out.println(tozer3.nextToken());
        System.out.println(tozer3.nextToken());
        System.out.println(tozer3.nextToken());
        System.out.println(tozer3.nextToken());
        System.out.println("=================================================");

    }
}
