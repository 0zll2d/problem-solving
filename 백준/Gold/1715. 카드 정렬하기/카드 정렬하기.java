import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        PriorityQueue<Integer> pq = new PriorityQueue<>();  // EdgeCase: 매번 정렬이 필요

        for(int i = 0; i < N; i++) {
            pq.offer(Integer.parseInt(br.readLine()));
        }

        int answer = 0;

        while(pq.size() > 1) {
            int A = pq.poll();
            int B = pq.poll();

            answer += (A + B);  // 합치기
            pq.offer(A + B);
        }

        System.out.println(answer);
        
    }

}
