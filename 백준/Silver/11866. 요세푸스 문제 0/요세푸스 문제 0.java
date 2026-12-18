import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        StringBuilder sb = new StringBuilder();
        sb.append("<");
        
        Deque<Integer> que = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            que.add(i);
        }

        int cnt = 1;
        while (!que.isEmpty()) {
            int num = que.pollFirst();
            if (cnt % k == 0) {
                sb.append(num).append(", ");
            } else {
                que.add(num);
            }
            cnt++;
        }
        sb.append(">");
        
        String ans = sb.toString();
        ans = ans.replace(", >", ">");
        System.out.println(ans);   
    }
}
