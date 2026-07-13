public class Token {
    private int num;
    private char operator;
    private TokenType type;

    public Token(int num) {
        this.num = num;
        this.type = TokenType.NUMBER;
    }

    public Token(char operator) {
        this.operator = operator;
        this.type = TokenType.OPERATOR;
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
    public TokenType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Token{num=" + num + ", operator=" + operator + "}";
    }
}
