public class Calc {
    public static int add(int a, int b){
        return a+b;
    }

    public static int sub(int a, int b){
        return a-b;
    }

    public static int mul(int a, int b){
        return a*b;  // 2* b
    }
    public static int run(String s){
        String no_space=s.replace(" ","");

        for(int i=no_space.length()-1;i>=0;i--){
            if(no_space.charAt(i)=='+'){
                return add(run(no_space.substring(i+1,no_space.length())),run(no_space.substring(0,i)));
            }

            else if(no_space.charAt(i)=='-') {
                if(no_space.charAt(i-1)=='*') return mul(run(no_space.substring(0,i-1)),-Integer.parseInt(no_space.substring(i+1,no_space.length())));
                return sub(run(no_space.substring(0,i)),run(no_space.substring(i+1,no_space.length())));
            }

            else if(no_space.charAt(i)==')'){
                for(int k=i-1;k>=0;k--){
                    if(no_space.charAt(k)=='('){
                        return run(no_space.substring(k+1,i));
                    }
                }
            }
        }

        for(int i=0;i<no_space.length();i++){
            if(no_space.charAt(i)=='*'){
                return mul(run(no_space.substring(0,i)),run(no_space.substring(i+1,no_space.length())));
            }
        }

        return Integer.parseInt(no_space);
    }
}
