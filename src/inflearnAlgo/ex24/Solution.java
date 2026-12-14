package inflearnAlgo.ex24;

import java.util.*;
public class Solution {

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

    public int answer(int n) {
        return 0;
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
    }
}