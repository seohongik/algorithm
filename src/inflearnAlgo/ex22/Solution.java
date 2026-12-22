package inflearnAlgo.ex22;

import java.util.Arrays;
import java.util.Scanner;

public class Solution {

    static final int[] dr = {-1, 0, 1, 0}; // 상, 우, 하, 좌
    static final int[] dc = {0, 1, 0, -1};

    public int solution(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        int[][] vertexs = new int[grid.length][grid.length];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                for (int d = 0; d < 4; d++) {
                    int curr = grid[r][c];
                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                        continue; // 격자 범위를 벗어나면 건너뜀
                    }
                    int neighborValue = grid[nr][nc];
                    if(curr>neighborValue){
                        vertexs[r][c] = 1;
                    }else {
                        vertexs[r][c] = 0;
                        break; // 이것도 핵심
                    }
                }
            }
        }

        return Arrays.stream(vertexs).flatMapToInt(Arrays::stream).sum();
    }

    public int answer(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        int answer = 0;

        for (int r = 0; r < rows; r++) {
            boolean isVertex = true;
            for (int c = 0; c < cols; c++) {
                for (int d = 0; d < 4; d++) {
                    int nr = r+dr[d];
                    int nc = c+dc[d];

                    if(nr < 0 || nr >= rows || nc < 0 || nc >= cols && grid[nr][nc]>=grid[r][c]){
                        isVertex = false;
                        break;
                    }
                }
                if(isVertex){
                    answer++;
                }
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
        int[][] array = new int[n][n];
        for (int i=0; i< array.length; i++){

            for (int j =0; j<array.length; j++){
                array[i][j]= sc.nextInt();
            }

        }
        int result = solution.solution(array);
        System.out.println(result);
    }
}