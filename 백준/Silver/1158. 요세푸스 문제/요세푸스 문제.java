import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        Deque<Integer> q = new ArrayDeque<>();

        for(int i = 1; i <= N; i++) {
            q.offer(i);
        }

        List<Integer> answer = new ArrayList<>();

        while(!q.isEmpty()) {
            for(int i = 1; i < K; i++) {
                q.offer(q.poll());
            }

            // K번째 수
            int k = q.poll();
            answer.add(k);
        }
                                                     
        System.out.print("<");
        for(int i = 0; i < N; i++) {
            System.out.print(answer.get(i));
            if(i < N - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(">");

    }
}
