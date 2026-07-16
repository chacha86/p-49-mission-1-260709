public class Calc {
    public static int add(int a, int b){
        return a+b;
    }

    public static int sub(int a, int b){
        return a-b;
    }

    public static int mul(int a, int b){
        return a*b;
    }
    public static int run(String s){
        String no_space=s.replace(" ","");

        for(int i=no_space.length()-1;i>=0;i--){
            if(no_space.charAt(i)=='+'){
                return add(Integer.parseInt(no_space.substring(i+1,no_space.length())),run(no_space.substring(0,i)));
            }

            else if(no_space.charAt(i)=='-') {
                if(no_space.charAt(i-1)=='*'){
                    return mul(Integer.parseInt(no_space.substring(0,i-1)),-Integer.parseInt(no_space.substring(i+1,no_space.length())));
                }
                return sub(run(no_space.substring(0,i)),Integer.parseInt(no_space.substring(i+1,no_space.length())));
            }

            else if(no_space.charAt(i)=='*'){
                return mul(Integer.parseInt(no_space.substring(i+1,no_space.length())),run(no_space.substring(0,i)));
            }
        }

        return Integer.parseInt(no_space);
    }
}
