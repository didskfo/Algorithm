import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        while (true) {
            String input = br.readLine();
            if (input.equals(".")) break;

            char[] arr = input.toCharArray();
            Stack<Character> stack = new Stack<>();

            boolean check = true;

            for (char c : arr) {
                if (c == '(') stack.add(c);
                else if (c == '[') stack.add(c);
                else if (c == ')') {
                    if (stack.isEmpty() || stack.peek() == '[') {
                        check = false;
                        break;
                    } else stack.pop();
                } else if (c == ']') {
                    if (stack.isEmpty() || stack.peek() == '(') {
                        check = false;
                        break;
                    } else stack.pop();
                }
            }

            if (check && stack.isEmpty()) sb.append("yes").append("\n");
            else sb.append("no").append("\n");
        }

        System.out.println(sb);
    }
}
