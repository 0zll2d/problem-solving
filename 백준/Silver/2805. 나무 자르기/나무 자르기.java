import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int[] trees = new int[N];

        for(int i = 0; i < N; i++) {
            trees[i] = Integer.parseInt(st.nextToken());
        }

        // EdgeCase: 10^9 큰 수 확인하면 오버플로우 주의하기
        // 파라매트릭 서치: 나무 높이
        int left = 0;
        int right = 1000000000;

        while(left <= right) {
            int mid = left + (right - left) / 2;

            if(cutTrees(trees, mid) >= M) { // 잘린 나무 길이의 합이 M이상이어야 한다. => upper_bound - 1이 가장 큰 값, lower_bound는 만족하는 가장 작은 값
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println(left - 1);   // upper_bound는 초과이기 때문에 항상 left - 1을 해야 한다.

    }

    // EdgeCase: N <= 10^6(백만), trees[i](= 나무 높이) <= 10^9 (10억)이기 때문에 int 반환 시 오버플로우 발생
    public static long cutTrees(int[] trees, int level) {
        long remain = 0; // 자른 뒤 나무

        for(int tree : trees) {
            if(tree >= level) {
                remain += (tree - level);
            }
        }

        return remain;
    }
}
