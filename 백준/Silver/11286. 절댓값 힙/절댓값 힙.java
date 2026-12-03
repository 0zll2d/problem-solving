import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if(a[0] == b[0]) {
                return a[1] - b[1];
            }
            return a[0] - b[0];
        }); // {절댓값, 실제값}

        StringBuilder answer = new StringBuilder();

        for(int i = 0; i < N; i++) {
            int x = Integer.parseInt(br.readLine());

            if(x == 0) {
                answer.append((pq.isEmpty() ? 0 : pq.poll()[1]))
                        .append('\n');
            } else {
                pq.offer(new int[]{Math.abs(x), x});
            }
        }

        System.out.println(answer);

    }
}
