public class Token {
    private int num;
    private char operator;

    public Token(int num, char operator){
        this.num = num;
        this.operator = operator;
    }
    public int getNum() {
        return num;
    }
    public void setNum(int num){
        this.num = num;
    }
    public char getOperator(){
        return operator;
    }
    public void setOperator(char operator) {
        this.operator = operator;
    }

    @Override
    public String toString() {
        return "Token{num=" + num + ", operator=" + operator + "}";
    }
}
