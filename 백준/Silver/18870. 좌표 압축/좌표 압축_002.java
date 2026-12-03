import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[N];

        Set<Integer> s = new HashSet<>();   // X 좌표 중복 제거

        for(int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            s.add(arr[i]);
        }

        List<Integer> x = new ArrayList<>(s);

        Collections.sort(x); // 중복을 제거한 x 좌표 정렬

        Map<Integer, Integer> indexes = new HashMap<>();

        for(int i = 0; i < x.size(); i++) {
            indexes.put(x.get(i), i);
        }

        StringBuilder answer = new StringBuilder();

        for(int num : arr) {
            answer.append(indexes.get(num))
                    .append(' ');
        }

        System.out.println(answer);

    }
}
