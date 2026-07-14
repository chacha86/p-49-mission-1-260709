public class Calc{
    String input;
    int pos;

    private Calc(String input){
        this.input = input.replaceAll("\\s+","");
    }

    public static int run(String input){
        /*String[] inputBits= input.split(" ");
        int value = Integer.parseInt(inputBits[0]);
        for(int i = 1; i< inputBits.length;i+=2){
            String op = inputBits[i];
            if(op.equals("+")) value+=Integer.parseInt(inputBits[i+1]);
            else if (op.equals("-")) value -=Integer.parseInt(inputBits[i+1]);
            else if (op.equals("*")) value *= Integer.parseInt(inputBits[i+1]);
        }
        return value;*/
        // t12까지의 코드들
        return new Calc(input).CalcExpression();
    }

    private int CalcExpression(){
        int value = CalcTerm();
        while (pos < input.length()){
            if(input.charAt(pos) == '+'){
                pos++;
                value += CalcTerm();
            }
            else if (input.charAt(pos) == '-'){
                pos++;
                value -= CalcTerm();
            }
            else break;
        }
        return value;
    }

    private int CalcTerm(){
        int value = CalcFactor();
        while(pos<input.length()){
            if(input.charAt(pos) == '*'){
                pos++;
                value *= CalcFactor();
            }
            else break;
        }
        return value;
    }

    private int CalcFactor(){
        if(input.charAt(pos) == '-') {
            pos++;
            return -CalcFactor();
        }

        if(input.charAt(pos) == '('){
            pos++;
            int value = CalcExpression();
            pos++;
            return value;
        }
        return CalcNumber();
    }

    private int CalcNumber(){
        int start = pos;
        while(pos < input.length() && Character.isDigit(input.charAt(pos))){
            pos++;
        }
        return Integer.parseInt(input.substring(start,pos));
    }
}
