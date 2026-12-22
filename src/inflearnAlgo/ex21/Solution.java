package inflearnAlgo.ex21;

import java.util.Scanner;

public class Solution {

    public int solution(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        int cross1=0;
        int cross2=0;
        int max =0;
        for (int r = 0; r < rows; r++) {

            cross1 += grid[r][r];
            cross2 += grid[r][grid.length - r - 1];
            int row = 0;
            int col = 0;
            for (int c = 0; c < cols; c++) {
                row += grid[r][c];
                col += grid[c][r];
            }

            max = Math.max(max, Math.max(row, col));
        }
        return Math.max(max,Math.max(cross1,cross2));
    }

    private int answer(int[][] grid){
        int answer = Integer.MIN_VALUE;

        for (int r = 0; r < grid.length; r++) {
            int sum1 = 0;
            int sum2 = 0;
            for (int c = 0; c < grid[0].length; c++) {
                 sum1 += grid[r][c];
                 sum2 += grid[c][r];
            }
            answer = Math.max(answer, Math.max(sum1, sum2));
        }
        int sum1 = 0;
        int sum2 = 0;
        for (int r = 0; r < grid.length; r++) {
            sum1 += grid[r][r];
            sum2 += grid[r][grid.length - r - 1];
        }
        answer = Math.max(answer, Math.max(sum1, sum2));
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