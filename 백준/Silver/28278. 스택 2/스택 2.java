import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        Stack<String> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            String input = br.readLine();
            char num = input.charAt(0);
            if (num == '1') {
                stack.add(input.split(" ")[1]);
            } else if (num == '2') {
                sb.append(stack.isEmpty() ? -1 : stack.pop()).append("\n");
            } else if (num == '3') {
                sb.append(stack.size()).append("\n");
            } else if (num == '4') {
                sb.append(stack.isEmpty() ? 1 : 0).append("\n");
            } else {
                sb.append(stack.isEmpty() ? -1 : stack.peek()).append("\n");
            }
        }

        System.out.println(sb);
    }
}
