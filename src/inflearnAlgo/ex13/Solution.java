package inflearnAlgo.ex13;

import java.util.Scanner;

public  class Solution {

    public String solution(int n, int[] s){

        StringBuilder sb = new StringBuilder();
        sb.append(s[0]).append(" ");

        for (int i = 1; i < s.length; i++) {
            if (s[i] > s[i - 1]) {
                sb.append(s[i]).append(" ");
            }
        }
        return sb.toString();
    }

    public String answer(int n, int[] s){
        StringBuilder sb = new StringBuilder();
        sb.append(s[0]).append(" ");

        for (int i = 1; i < s.length; i++) {
            if (s[i] > s[i - 1]) {
                sb.append(s[i]).append(" ");
            }
        }
        return sb.toString();
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] array = new int[n];
        int i = 0;
        while (n-- > 0) {
            array[i] = sc.nextInt();
            i++;
        }
        System.out.println(solution.solution(n,array));
    }
}
