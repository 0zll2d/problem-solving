import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());

        Deque<Integer> dq = new ArrayDeque<>();

        for(int i = 1; i <= N; i++) {
            dq.offer(i);
        }

        int M = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());

        int answer = 0;

        for(int i = 0; i < M; i++) {
            int num = Integer.parseInt(st.nextToken());

            int idx = 0;

            for(int x: dq) {
                if(x == num) {
                    break;
                }
                idx++;
            }

            // 앞과 뒤 사이 거리 비교
            int front = idx + 1;        // 앞에서부터 idx 까지의 거리
            int back = dq.size() - idx; // 뒤에서부터 idx 까지의 거리, 덱의 크기가 계속 변하므로 dq.size()가 아닌 N으로 두면 거리 계산에 오차가 생김

            if(front <= back) {    // EdgeCase: 거리가 같으면, 항상 앞이 더 작음 -> 뒤는 본인까지 앞으로 이동 후(+1) pop 해야 하기 때문

                while(idx > 0) {
                    dq.offerLast(dq.pollFirst());
                    idx--;
                }

                answer += (front - 1);    // 본인은 따로 연산이 필요하지 않으므로 -1
            } else if(front > back) {

                while(idx < dq.size()) {
                    dq.offerFirst(dq.pollLast());
                    idx++;
                }

                answer += back;   // 본인도 앞으로 이동해야 하기 때문에 거리 그대로
            }

            dq.pollFirst();
        }

        System.out.println(answer);

    }
}
