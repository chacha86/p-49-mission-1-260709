import java.util.Arrays;
import java.util.List;

public class Calc {

    public static int run(String ques) {
        while(ques.contains("(")){
            int right = ques.indexOf(")");
            int left = ques.lastIndexOf("(", right);

            String innerQues = ques.substring(left + 1, right);
            int innerResult = run(innerQues);
            ques = ques.substring(0, left) + innerResult + ques.substring(right + 1);
        }

        List<String> qst = Arrays.stream(ques.split(" "))
                .toList();
        if (qst.size() == 1) {
            return Integer.parseInt(qst.get(0));
        }

        for (int i = qst.size()-1; i >= 0; i--) {
            String op = qst.get(i);
            if (op.equals("+")) {
                String left = String.join(" ", qst.subList(0, i));
                String right = String.join(" ", qst.subList(i + 1, qst.size()));

                return run(left) + run(right);

            } else if (op.equals("-")) {
                String left = String.join(" ", qst.subList(0, i));
                String right = String.join(" ", qst.subList(i + 1, qst.size()));

                return run(left) - run(right);
            }
        }
        for (int i = 0; i < qst.size(); i++) {
            String op = qst.get(i);
            if (op.equals("*")) {
                String left = String.join(" ", qst.subList(0, i));
                String right = String.join(" ", qst.subList(i + 1, qst.size()));
                return run(left) * run(right);
            }
        }
        for (int i = 0; i < qst.size(); i++) {
            String op = qst.get(i);
            if (op.equals("(") || op.equals(")")) {
                String left = String.join(" ", qst.subList(0, i));
                String right = String.join(" ", qst.subList(i + 1, qst.size()));
                return run(left) * run(right);
            }
        }
        return 0;
    }
}
