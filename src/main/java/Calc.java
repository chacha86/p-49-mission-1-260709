public class Calc {

    static int run(String num){


        String operators = num.replaceAll("[0-9\\s]", "");

        int sum = 0;

        if(operators.equals("+")){
            String[] arr = num.split(" \\+ ");

            int num1 = Integer.parseInt(arr[0]);
            int num2 = Integer.parseInt(arr[1]);
            sum = num1 + num2;

        }else if(operators.equals("-")){
            String[] arr = num.split(" - ");

            int num1 = Integer.parseInt(arr[0]);
            int num2 = Integer.parseInt(arr[1]);
            sum = num1 - num2;


        }

        return sum;

    }

}
