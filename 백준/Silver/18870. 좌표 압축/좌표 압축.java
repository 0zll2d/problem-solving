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

        StringBuilder answer = new StringBuilder();
        List<Integer> xpos = new ArrayList<>(s);

        Collections.sort(xpos);

        for(int i = 0; i < N; i++) {
            int target = arr[i];

            int left = 0;
            int right = xpos.size() - 1;

            while(left <= right) {
                int mid = left + (right - left) / 2;

                if(target > xpos.get(mid)) {    // lower_boound
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            answer.append(left).append(' ');
        }

        System.out.println(answer);
    }
}
