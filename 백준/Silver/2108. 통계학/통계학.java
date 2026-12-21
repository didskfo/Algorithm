import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        double sum = 0;
        int[] arr = new int[n];
        int min = 4000;
        int max = -4000;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(br.readLine());
            arr[i] = num;
            sum += num;
            map.put(num, map.getOrDefault(num, 0)+1);
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        Arrays.sort(arr);
        List<Integer> keySet = new ArrayList<>(map.keySet());
        keySet.sort((o1, o2) -> map.get(o2).compareTo(map.get(o1)));
        List<Integer> list = new ArrayList<>();
        int high = map.get(keySet.get(0));
        for (Integer key : keySet) {
            if (map.get(key) == high) list.add(key);
        }
        Collections.sort(list);

        StringBuilder sb = new StringBuilder();
        sb.append(Math.round(sum/n)).append("\n");
        sb.append(arr[n/2]).append("\n");
        sb.append(list.size()==1 ? list.get(0) : list.get(1)).append("\n");
        sb.append(max - min).append("\n");
        System.out.println(sb);
    }
}
