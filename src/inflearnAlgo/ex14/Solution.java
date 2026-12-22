package inflearnAlgo.ex14;

import java.util.Scanner;

public class Solution {

    public int solution(int n, int[] s) {
        int count = 1;
        int max = s[0];
        for (int i = 1; i < s.length; i++) {
            if (s[i] > max) {
                count++;
                max = s[i];
            }
        }
        return count;
    }

    public int answer(int n, int[] s){
        int count = 1;
        int max = s[0];
        for (int i = 1; i < s.length; i++) {
            if (s[i] > max) {
                count++;
                max = s[i];
            }
        }
        return count;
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
        System.out.print(solution.solution(n,array));
    }
}
