import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        int[] sushi = new int[N];

        for(int i = 0; i < N; i++) {
            sushi[i] = Integer.parseInt(br.readLine());
        }

        Map<Integer, Integer> m = new HashMap<>();

        for(int i = 0; i < k; i++) {
            int s = sushi[i];
            m.put(s, m.getOrDefault(s, 0) + 1);
        }

        int answer = 0;

        for(int i = 0; i < N; i++) {

            // 연속한 k개의 스시 종류의 개수 확인
            answer = Math.max(answer, m.containsKey(c) ? m.size() : m.size() + 1);  // 쿠폰 적힌 종류 하나 추가 제공

            // i 번째 초밥 제거
            int prev = sushi[i];
            if(m.get(prev) == 1) {
                m.remove(prev);
            } else {
                m.put(prev, m.get(prev) - 1);
            }

            // (i + N)번째 초밥 추가
            int next = sushi[(i + k) % N];
            m.put(next, m.getOrDefault(next, 0) + 1);
        }

        System.out.println(answer);

    }
}
