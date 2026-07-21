import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calc {

    static int run(String expression){





        while (true) {
            Pattern pattern = Pattern.compile("\\([^()]+\\)");
            Matcher matcher = pattern.matcher(expression);

            if(matcher.find()){
                String bracketExpr = matcher.group();
                String innerExpr = bracketExpr.substring(1, bracketExpr.length() -1);

                int innerResult = run(innerExpr);
                expression = matcher.replaceFirst(String.valueOf(innerResult));




            }else{
                break;
            }



        }




        while (true){

            Pattern pattern = Pattern.compile("-?\\d+\\s*\\*\\s*-?\\d+");
            Matcher matcher = pattern.matcher(expression);

            if(matcher.find()){
                String firstMatch = matcher.group();
                String[] parts = firstMatch.split("\\*");
                int num1 = Integer.parseInt(parts[0].trim());
                int num2 = Integer.parseInt(parts[1].trim());


                int result = num1 * num2;
                expression = matcher.replaceFirst(String.valueOf(result));


            }else{
                break;
            }


        }

        String operators = expression.replaceAll("-\\d+|\\d+", "").trim();
        String[] operatorArray = operators.split("\\s+");

        String[] numberString = expression.split("\\s+[\\+\\-\\*]\\s+");
        int[] numbers = new int[numberString.length];

        for(int i =0; i< numberString.length; i++){
            numbers[i] = Integer.parseInt(numberString[i]);
        }

        int sum = numbers[0];


        for(int i = 0; i< operatorArray.length;i++){

            if(operatorArray[i].equals("+")){
                sum = sum + numbers[i+1];
            }
            if(operatorArray[i].equals("-")){
                sum = sum - numbers[i+1];
            }
            if(operatorArray[i].equals("*")){
                sum = sum * numbers[i+1];
            }
        }

        return sum;


    }

}
