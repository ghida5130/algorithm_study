import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int X = Integer.parseInt(st.nextToken());

        // 방문자 수 입력 받기
        st = new StringTokenizer(br.readLine());
        int[] visitors = new int[N];
        for(int i = 0;i<N;i++) {
            visitors[i] = Integer.parseInt(st.nextToken());
        }

        int maxVisit = 0;
        int countArea = 1;
        int nowSum = 0;

        // 첫번째 구간합 구하기
        for(int i = 0;i<X;i++) {
            maxVisit += visitors[i];
        }
        nowSum = maxVisit;
        
        // 슬라이딩윈도우로 구간 거치며 계산
        for(int front = X;front<N;front++) {
            int backIdx = front - X;
            nowSum = nowSum + visitors[front] - visitors[backIdx];
            if(nowSum > maxVisit) {
                maxVisit = nowSum;
                countArea = 1;
            } else if(nowSum == maxVisit) {
                countArea++;
            }
        }

        // 정답 출력
        if(maxVisit == 0) {
            System.out.println("SAD");
        } else {
            System.out.println(maxVisit);
            System.out.println(countArea);
        }
    }
}