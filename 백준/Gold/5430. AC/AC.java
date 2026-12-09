import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder answer = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        while(T-- > 0) {
            char[] ps = br.readLine().toCharArray();
            int n = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine(), "[],");

            Deque<String> dq = new ArrayDeque<>();

            for(int i = 0; i < n; i++) {
                dq.offer(st.nextToken());
            }

            boolean isFront = true;
            boolean isError = false;

            for(char p : ps) {
                if(p == 'R') {
                    isFront = !isFront;
                } else if(p == 'D') {
                    if(dq.isEmpty()) {
                        isError = true;
                        break;
                    }

                    if(isFront) {
                        dq.pollFirst();
                    } else {
                        dq.pollLast();
                    }
                }
            }

            if(isError) {
                answer.append("error\n");
            } else {
                answer.append('[');
                while(!dq.isEmpty()) {
                    answer.append(isFront ? dq.pollFirst() : dq.pollLast());
                    if(!dq.isEmpty()) {
                        answer.append(',');
                    }
                }
                answer.append("]\n");
            }

        }

        System.out.println(answer);

    }
}
