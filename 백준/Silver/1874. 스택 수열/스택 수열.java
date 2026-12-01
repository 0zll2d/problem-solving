import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        Deque<Integer> stk = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        boolean possible = true;
        int idx = 0;
        int num = 1;

        while(idx < n) {
            int target = arr[idx];

            while(num <= target) {
                stk.push(num++);
                sb.append('+').append('\n');
            }

            if(stk.peek() != target) {
                possible = false;
                break;
            }

            stk.pop();  // EdgeCase: 스택에서 pop한 숫자들의 순서가 주어진 값(target)과 일치하는 지 확인
            sb.append('-').append('\n');

            idx++;
        }

        System.out.println(possible ? sb.toString() : "NO");

    }
}
