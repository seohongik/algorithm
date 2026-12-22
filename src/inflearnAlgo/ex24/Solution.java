package inflearnAlgo.ex24;

import java.util.*;
public class Solution {

    // 가독성은 내 코드가 더 좋다
    public int solution(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        Set<String> candidate = new HashSet<>(); // 한 번이라도 앞선 짝
        Set<String> fail = new HashSet<>();      // 한 번이라도 뒤처진 짝

        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                for (int k = 0; k < col; k++) {
                    String pair = grid[j][i] + " " + grid[j][k];
                    if (k > i) candidate.add(pair);
                    else       fail.add(pair);
                }
            }
        }

        candidate.removeAll(fail); // 탈락한 짝은 마지막에 한꺼번에 제거
        return candidate.size();
    }

    public int answer(int n,int m , int[][] arrays) {

        // n=학생수 , m=테스트 수
        //i = 학생번호  j = 학생번호 (맨토 맨티 학생 조합) => n
        //k = 테스트 번호 m-1
        //s = 등수 n-1
        // 맨토 맨티 만들고 등수 따진다
        // if(arrays[k][s]){  pi = s; } k번째 테스트에서 i의 등수
        // if(arrays[k][s]){  pj = s; } k번째 테스트에서 j의 등수
        // if (pi<pj) {cnt++;}
        // if( m== cnt) answer++
        // return answer
        int answer = 0;

        for (int i = 1; i <= n; i++) {              // i = 멘토 학생번호
            for (int j = 1; j <= n; j++) {          // j = 멘티 학생번호
                int cnt = 0;

                for (int k = 0; k < m; k++) {       // k = 테스트 번호 (0 ~ m-1)
                    int pi = 0, pj = 0;

                    for (int s = 0; s < n; s++) {   // s = 등수 (0 ~ n-1)
                        if (arrays[k][s] == i) pi = s;   // k번째 테스트에서 i의 등수
                        if (arrays[k][s] == j) pj = s;   // k번째 테스트에서 j의 등수
                    }

                    if (pi < pj) cnt++;             // 이 테스트에서 i가 앞섬
                }

                if (cnt == m) answer++;             // 모든 테스트에서 앞섰으면 짝 성립
            }
        }
        return answer;
    }

    // 클로드 답
    public int rankSolution(int n, int m, int[][] arrays) {
        // 1. 등수표 만들기: rank[k][학생번호] = k번째 테스트에서의 등수
        int[][] rank = new int[m][n + 1];
        for (int k = 0; k < m; k++)
            for (int s = 0; s < n; s++)
                rank[k][arrays[k][s]] = s;

        // 2. 멘토 i, 멘티 j 짝마다 모든 테스트 확인
        int answer = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == j) continue;
                boolean ok = true;
                for (int k = 0; k < m; k++) {
                    if (rank[k][i] > rank[k][j]) {   // 한 번이라도 뒤처지면
                        ok = false;
                        break;                        // 더 볼 필요 없음
                    }
                }
                if (ok) answer++;
            }
        }
        return answer;
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] array = new int[m][n];
        for (int i=0; i<m; i++){

            for (int j =0; j<n; j++){
                array[i][j]= sc.nextInt();
            }

        }
        int result = solution.solution(array);
        System.out.println(result);
        result = solution.answer(n,m,array);
        System.out.println(result);
    }
}