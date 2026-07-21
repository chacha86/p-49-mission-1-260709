import java.util.Arrays;

public class Calculator {
    /*
    //CalculatorTest 통과
    public int plus(int num1, int num2) {
        return num1 + num2;
    }
     */
/*
    //CalcTest의 test 11번까지 통과
    public int run(String calc) {
        System.out.println(calc);

        String[] strCalc = calc.split(" ");
        int rst = 0;
        for (int i = 0; i < strCalc.length; i++) {
            System.out.println(strCalc[i]);

            if (strCalc[i].equals("+")) {
                if (i == 1) {
                    rst = Integer.parseInt(strCalc[i - 1]) + Integer.parseInt(strCalc[i + 1]);
                } else {
                    rst = rst + Integer.parseInt(strCalc[i + 1]);
                }
            } else if (strCalc[i].equals("-")) {
                if (i == 1) {
                    rst = Integer.parseInt(strCalc[i - 1]) - Integer.parseInt(strCalc[i + 1]);
                } else {
                    rst = rst - Integer.parseInt(strCalc[i + 1]);
                }

            }

        }
        return rst;
    }

 */

    /*
    //CalcTest의 test 17번까지 통과
    public int run(String calc){
        String[] strCalc = calc.split(" ");
        String[] calculatedStrCalc = calculateMultiply(strCalc);
        return calculateAddSubtract(calculatedStrCalc);
    }

    public int calculateAddSubtract(String[] strCalc){
        if (strCalc.length == 1){
            return Integer.parseInt(strCalc[0]);
        }

        int intRst = 0;
        if (strCalc[1].equals("+")){
            intRst = Integer.parseInt(strCalc[0]) + Integer.parseInt(strCalc[2]);
        } else if (strCalc[1].equals("-")){
            intRst = Integer.parseInt(strCalc[0]) - Integer.parseInt(strCalc[2]);
        }

        String[] beforeCal = Arrays.copyOfRange(strCalc, 3, strCalc.length);
        String[] newCalAddSubtract = new String[strCalc.length - 2];
        newCalAddSubtract[0] = String.valueOf(intRst);

        for (int i = 0; i < beforeCal.length; i++){
            newCalAddSubtract[i + 1] = beforeCal[i];
        }

        return calculateAddSubtract(newCalAddSubtract);
    }

    public String[] calculateMultiply(String[] strCalc) {
        int index = -1;
        for (int i = 0; i <strCalc.length; i++){
            if(strCalc[i].equals("*")){
                index = i;
                break;
            }
        }

        if (index == -1){
            return strCalc;
        }

        int intRst =  Integer.parseInt(strCalc[index - 1]) * Integer.parseInt(strCalc[index + 1]);

        String[] newCalMultiply = new String[strCalc.length - 2];
        newCalMultiply[index - 1] = String.valueOf(intRst);

        if (index != 1){
            String[] beforeCalLeft = Arrays.copyOfRange(strCalc, 0, index - 1);
            for (int i = 0; i < index - 1; i++){
                newCalMultiply[i] = beforeCalLeft[i];
            }
        }
        String[] beforeCalRight = Arrays.copyOfRange(strCalc, index + 2, strCalc.length);
        for (int i = 0; i < beforeCalRight.length; i++){
            newCalMultiply[i + index] = beforeCalRight[i];
        }

        System.out.println(Arrays.toString(newCalMultiply));

        return calculateMultiply(newCalMultiply);
    }

     */

    //CalcTest의 test 28번까지 통과
    public int run(String calc){
        String token = calc.replace("(", " ( ").replace(")", " ) ");
        String[] strCalc = token.trim().split("\\s+");
        String[] bracketStrCalc = calculateBracket(strCalc);
        String[] calculatedStrCalc = calculateMultiply(bracketStrCalc);
        return calculateAddSubtract(calculatedStrCalc);
    }

    public int calculateAddSubtract(String[] strCalc){
        if (strCalc.length == 1){
            return Integer.parseInt(strCalc[0]);
        }

        int intRst = 0;
        if (strCalc[1].equals("+")){
            intRst = Integer.parseInt(strCalc[0]) + Integer.parseInt(strCalc[2]);
        } else if (strCalc[1].equals("-")){
            intRst = Integer.parseInt(strCalc[0]) - Integer.parseInt(strCalc[2]);
        }

        String[] beforeCal = Arrays.copyOfRange(strCalc, 3, strCalc.length);
        String[] newCalAddSubtract = new String[strCalc.length - 2];
        newCalAddSubtract[0] = String.valueOf(intRst);

        for (int i = 0; i < beforeCal.length; i++){
            newCalAddSubtract[i + 1] = beforeCal[i];
        }

        return calculateAddSubtract(newCalAddSubtract);
    }

    public String[] calculateMultiply(String[] strCalc) {
        int index = -1;
        for (int i = 0; i <strCalc.length; i++){
            if(strCalc[i].equals("*")){
                index = i;
                break;
            }
        }

        if (index == -1){
            return strCalc;
        }

        int intRst =  Integer.parseInt(strCalc[index - 1]) * Integer.parseInt(strCalc[index + 1]);

        String[] newCalMultiply = new String[strCalc.length - 2];
        newCalMultiply[index - 1] = String.valueOf(intRst);

        if (index != 1){
            String[] beforeCalLeft = Arrays.copyOfRange(strCalc, 0, index - 1);
            for (int i = 0; i < index - 1; i++){
                newCalMultiply[i] = beforeCalLeft[i];
            }
        }
        String[] beforeCalRight = Arrays.copyOfRange(strCalc, index + 2, strCalc.length);
        for (int i = 0; i < beforeCalRight.length; i++){
            newCalMultiply[i + index] = beforeCalRight[i];
        }

        System.out.println(Arrays.toString(newCalMultiply));

        return calculateMultiply(newCalMultiply);
    }

    public String[] calculateBracket(String[] strCalc){
        int closeIndex = -1; // ")" index
        for (int i = 0; i < strCalc.length; i++) {
            if(strCalc[i].equals(")")){
                closeIndex = i;
                break;
            }
        }

        if(closeIndex == -1){
            return strCalc;
        }

        int openIndex = -1; // "(" index
        for (int i = closeIndex -1; i >= 0; i--){
            if (strCalc[i].equals("(")){
                openIndex = i;
                break;
            }
        }

        String[] innerCalc = Arrays.copyOfRange(strCalc, openIndex + 1, closeIndex);
        String[] calculatedInner = calculateMultiply(innerCalc);
        int innerRst = calculateAddSubtract(calculatedInner);

        boolean minusSign = false;
        if ((openIndex > 0 && strCalc[openIndex - 1].equals("-") &&  openIndex -1 == 0)
                || (openIndex > 1 && strCalc[openIndex - 1].equals("-")
                && (strCalc[openIndex - 2].equals("+") || strCalc[openIndex - 2].equals("-")
                || strCalc[openIndex - 2].equals("*") || strCalc[openIndex - 2].equals("(")))){
            minusSign = true;
        }

        int newStartIndex = openIndex;
        if (minusSign){
            innerRst = -innerRst;
            newStartIndex = openIndex - 1;
        }

        int newCalcLength = newStartIndex + (strCalc.length - closeIndex);
        String[] newCalBracket = new String[newCalcLength];
        newCalBracket[newStartIndex] = String.valueOf(innerRst);
        if (openIndex != 0){
            String[] beforeCalLeft = Arrays.copyOfRange(strCalc, 0, newStartIndex);
            for (int i = 0; i < newStartIndex; i++){
                newCalBracket[i] = beforeCalLeft[i];
            }
        }
        String[] beforeCalRight = Arrays.copyOfRange(strCalc, closeIndex + 1, strCalc.length);
        for (int i = 0; i < beforeCalRight.length; i++){
            newCalBracket[newStartIndex + 1 + i] = beforeCalRight[i];
        }
        System.out.println(newCalBracket);

        return calculateBracket(newCalBracket);

    }
}
