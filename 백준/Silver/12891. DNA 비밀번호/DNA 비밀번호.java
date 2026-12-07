import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int S = Integer.parseInt(st.nextToken());
        int P = Integer.parseInt(st.nextToken());

        String dna = br.readLine();

        st = new StringTokenizer(br.readLine());
        Map<Character, Integer> conditions = new HashMap<>();   // 최소 사용 개수
        String dnaChar = "ACGT";   // DNA 문자
        int dnaCnt = 0;         // DNA 문자 > 0 조건 만족하는 문자의 수

        for(int i = 0; i < 4; i++) {
            char c = dnaChar.charAt(i);
            int cnt = Integer.parseInt(st.nextToken());

            conditions.put(c, cnt);

            if(cnt > 0) {
                dnaCnt++;
            }
        }

        // 슬라이딩 윈도우
        Map<Character, Integer> m = new HashMap<>();    // 부분 문자열에 포함된 DNA 문자의 개수

        for(int i = 0; i < P - 1; i++) {
            char c = dna.charAt(i);
            m.put(c, m.getOrDefault(c, 0) + 1);
        }

        int answer = 0;

        for(int start = 0, end = P - 1; end < S; start++, end++) {
            char s = dna.charAt(start);
            char e = dna.charAt(end);

            // dna[end] 해당하는 문자의 개수 + 1
            m.put(e, m.getOrDefault(e, 0) + 1);

            // 부분 문자열이 조건을 만족하는지 확인
            int cnt = 0;

            for(char c : m.keySet()) {
                if(conditions.get(c) == 0) {
                    continue;
                } else if(m.get(c) >= conditions.get(c)) {
                    cnt++;
                }
            }

            if(cnt == dnaCnt) {
                answer++;
            }

            // dna[start] 해당하는 문자의 개수 - 1
            m.put(s, m.get(s) - 1);
        }

        System.out.println(answer);

    }
}
