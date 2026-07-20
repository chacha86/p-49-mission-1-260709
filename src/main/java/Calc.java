public class Calc {

    static int run(String expression){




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
