public class Calculator {
    public int run(String str){

        boolean needPlus = str.contains(" + ") || str.contains(" - ");
        boolean needMultiply = str.contains(" * ");
        boolean needCompound = needPlus && needMultiply;
        boolean needBracket = str.contains("(") || str.contains(")");

        if(needBracket){
            str = eraseOuterBracket(str);
            str = convertMinusBracket(str);
        }

        if(needBracket || needCompound){
            str=splitStr(str);

            return run(str);
        }
        else if(needPlus){
            return addSub(str);
        }
        else if(needMultiply){
            return multiply(str);
        }
        else
            return Integer.parseInt(str);
    }

    public String splitStr(String str){
        int splitIdx=findSplitIndex(str);

        String str1 = str.substring(0,splitIdx-1);
        String str2 = str.substring(splitIdx+2);

        char operator = str.charAt(splitIdx);

        return run(str1) + " " + operator + " " + run(str2);
    }

    public String convertMinusBracket(String str){
        while(str.contains("-(")){
            int minusIdx= str.indexOf("-(");
            int start = minusIdx + 1;
            int end=start+1;
            int bracketCnt=0;

            for(int i=start;i<str.length();i++){
                char c=str.charAt(i);

                if(c=='(')
                    bracketCnt++;
                else if(c==')')
                    bracketCnt--;

                if(bracketCnt==0){
                    end=i;
                    break;
                }
            }

            String bracketStr=str.substring(start,end+1);

            str=str.substring(0,minusIdx) + bracketStr + " * -1" + str.substring(end+1);
        }

        return str;
    }

    public String eraseOuterBracket(String str){
        int outerCnt=0;

        while(str.charAt(outerCnt)=='(' && str.charAt(str.length()-1-outerCnt)==')'){
            outerCnt++;
        }

        if(outerCnt==0) {
            return str;
        }

        return str.substring(outerCnt, str.length()-outerCnt);
    }

    public int findSplitIndex(String str){
        int bracketCnt=0;

        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);

            if(c=='(')
                bracketCnt++;
            else if(c==')')
                bracketCnt--;
            else if(bracketCnt==0){
                if(c=='+' || (c=='-' && str.charAt(i+1)==' ')) {
                    return i;
                }
            }
        }

        bracketCnt=0;

        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);

            if(c=='(')
                bracketCnt++;
            else if(c==')')
                bracketCnt--;
            else if(bracketCnt==0){
                if(c=='*') {
                    return i;
                }
            }
        }

        return -1;
    }

    public int addSub(String str){
        str = str.replaceAll(" - ", " + -");
        String[] list=str.split(" \\+ ");
        int sum=0;

        for(int i=0;i<list.length;i++){
            sum+=Integer.parseInt(list[i]);
        }

        return sum;
    }

    public int multiply(String str){
        String[] list=str.split(" \\* ");
        int sum=1;

        for(int i=0;i<list.length;i++){
            sum*=Integer.parseInt(list[i]);
        }

        return sum;
    }
}
