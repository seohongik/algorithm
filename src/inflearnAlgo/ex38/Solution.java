package inflearnAlgo.ex38;

import java.util.Objects;
import java.util.Scanner;
import java.util.Stack;

public class Solution {

    /*
5
0 0 0 0 0
0 0 1 0 3
0 2 5 0 1
4 2 4 4 2
3 5 1 3 1
8
1 5 3 5 1 2 1 4
    * */

    public int solution(int n , int[][] boards,int m,int[] moves) {

        Stack<Integer> stack = new Stack<>();
        boolean[][] visited = new boolean[n][n];

        int cnt = 0;
        for (int movement = 0; movement < m; movement++) {
            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (boards[j][i] == 0|| visited[j][i]) {
                        continue;
                    }

                    if((i+1)==moves[movement]){
                        visited[j][i] = true;
                        stack.push(boards[j][i]);
                        if(stack.size()>1){
                            if(Objects.equals(stack.get(stack.size() - 2), stack.get(stack.size() - 1))){
                                stack.pop();
                                stack.pop();
                                cnt+=2;
                            }
                        }
                        break; // 담았으니까 멈춘다
                    }
                }
            }
        }

        return cnt;
    }

}

class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] board = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = sc.nextInt();
            }
        }

        int m = sc.nextInt();
        int[] moves = new int[m];
        for (int i = 0; i < m; i++) {
            moves[i] = sc.nextInt();
        }

        System.out.print(solution.solution(n,board,m,moves));
    }
}