import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String input = br.readLine();
            if (input.length() >= m) {
                map.put(input, map.getOrDefault(input, 0)+1);
            }
        }

        List<String> keySet = new ArrayList<>(map.keySet());
        keySet.sort((o1, o2) -> {
            if (map.get(o1) != map.get(o2)) {
                return Integer.compare(map.get(o2), map.get(o1));
            }

            if (o1.length() != o2.length()) {
                return Integer.compare(o2.length(), o1.length());
            }

            return o1.compareTo(o2);
        });

        StringBuilder sb = new StringBuilder();
        for (String key : keySet) {
            sb.append(key).append("\n");
        }

        System.out.println(sb);
    }
}
