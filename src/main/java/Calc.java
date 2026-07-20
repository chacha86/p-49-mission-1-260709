public class Calc {
    public static int run(String nums) {
        String[] parts = nums.split(" ");

        if (nums.contains("(")) {
            int open = nums.lastIndexOf("(");
            int close = nums.indexOf(")", open);

            String inner = nums.substring(open + 1, close);
            int innerResult = run(inner);

            String target = nums.substring(open, close + 1);
            String newNums = nums.replace(target, Integer.toString(innerResult));

            return run(newNums);

        }

        int result = Integer.parseInt(parts[0]);

        for (int i = 1; i < parts.length - 1; i += 2) {
            if (parts[i].equals("*")) {
                int a = Integer.parseInt(parts[i - 1]) * Integer.parseInt(parts[i + 1]);

                String target = parts[i - 1] + " " + parts[i] + " " + parts[i + 1];
                String newNums = nums.replace(target, Integer.toString(a));

                return run(newNums);
            }
        }

        for (int k = 1; k < parts.length - 1; k += 2) {
            if (parts[k].equals("+")) {
                result += Integer.parseInt(parts[k + 1]);

            } else if (parts[k].equals("-")) {
                result -= Integer.parseInt(parts[k + 1]);
            }
        }

        return result;

    }
}


