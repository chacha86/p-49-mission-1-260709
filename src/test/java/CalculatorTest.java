


import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CalculatorTest {
    @Test
    @DisplayName("테스트 함수 실행")
    public void test1(){
        System.out.println("test1");
    }
    //실패테스트 생성
    @Test
    @DisplayName("플러스 함수 구현")
    public void t2(){
        Calculator cal = new Calculator();
        cal.plus(1,2);
    }
    @DisplayName("플러스 함수 1+2 테스트")
    @Test
    public void t3(){
        Calculator cal = new Calculator();
        int rst = cal.plus(1,2);
        Assertions.assertThat(rst).isEqualTo(3);

    }
    @DisplayName("플러스 함수 4+6 테스트")
    @Test
    public void t4(){
        Calculator cal = new Calculator();
        int rst = cal.plus(4,6);
        Assertions.assertThat(rst).isEqualTo(10);

    }
    @DisplayName("플러스 함수 1+4 테스트")
    @Test
    public void t5(){
        Calculator cal = new Calculator();
        int rst = cal.plus(1,4);
        Assertions.assertThat(rst).isEqualTo(5);

    }
    @DisplayName("마이너스 함수 4-1 테스트")
    @Test
    public void t6(){
        Calculator cal = new Calculator();
        int rst = cal.minus(4,1);
        Assertions.assertThat(rst).isEqualTo(3);

    }
    @DisplayName("마이너스 함수 1-4 테스트")
    @Test
    public void t7(){
        Calculator cal = new Calculator();
        int rst = cal.minus(1,4);
        Assertions.assertThat(rst).isEqualTo(-3);

    }
    @DisplayName("곱하기 함수 3*4 테스트")
    @Test
    public void t8(){
        Calculator cal = new Calculator();
        int rst = cal.multiply(3,4);
        Assertions.assertThat(rst).isEqualTo(12);

    }
    @DisplayName("나누기 함수 4/4 테스트")
    @Test
    public void t9(){
        Calculator cal = new Calculator();
        int rst = cal.divide(4,4);
        Assertions.assertThat(rst).isEqualTo(1);

    }
    @DisplayName("문자열 1+4 테스트")
    @Test
    public void t10() {
        Calculator cal = new Calculator();
        int rst = cal.cal("1 + 4");
        Assertions.assertThat(rst).isEqualTo(5);
    }
    @DisplayName("문자열 1*4 테스트")
    @Test
    public void t11(){
        Calculator cal = new Calculator();
        int rst = cal.cal("1 + 4");
        Assertions.assertThat(rst).isEqualTo(4);

    }
    @DisplayName("문자열 10-10-10-10 테스트")
    @Test
    public void t12(){
        Calculator cal = new Calculator();
        int rst = cal.calMulti("1 + 4");
        Assertions.assertThat(rst).isEqualTo(4);

    }
}
