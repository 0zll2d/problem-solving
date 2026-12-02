import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[N];

        for(int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int[] answer = new int[N];
        Deque<int[]> stk = new ArrayDeque<>();  // {arr[i], i}

        for(int i = N - 1; i >= 0; i--) {
            while(!stk.isEmpty() && stk.peek()[0] < arr[i]) {
                int[] tower = stk.pop();
                answer[tower[1]] = i + 1;
            }

            stk.push(new int[]{arr[i], i});
        }

        for(int i = 0; i < N; i++) {
            System.out.print(answer[i] + " ");
        }

    }

}