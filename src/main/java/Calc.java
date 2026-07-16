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

        int depth=0;

        for(int i=no_space.length()-1;i>=0;i--){

            if(no_space.charAt(i)==')') depth++;

            else if(no_space.charAt(i)=='(') depth--;

            else if(depth==0 && no_space.charAt(i)=='+'){
                return add(run(no_space.substring(i+1)),run(no_space.substring(0,i)));
            }

            else if(depth==0 && no_space.charAt(i)=='-') {
                if(i==0) continue;

                char previous = no_space.charAt(i-1);

                if(previous=='+' || previous=='-' || previous =='*' || previous == '(') continue;

                return sub(run(no_space.substring(0,i)),run(no_space.substring(i+1)));
            }

        }

        depth=0;

        for(int i=no_space.length()-1;i>=0;i--){

            if(no_space.charAt(i)==')') depth++;

            else if(no_space.charAt(i)=='(') depth--;

            else if(depth == 0 && no_space.charAt(i)=='*'){
                return mul(run(no_space.substring(0,i)),run(no_space.substring(i+1)));
            }
        }

        if(no_space.startsWith("(") && no_space.endsWith(")")){
            return run(no_space.substring(1,no_space.length()-1));
        }

        if(no_space.startsWith("-")) return -run(no_space.substring(1));

        return Integer.parseInt(no_space);
    }
}
