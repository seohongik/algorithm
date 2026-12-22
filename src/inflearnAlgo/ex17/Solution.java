package inflearnAlgo.ex17;

import java.util.Arrays;
import java.util.Scanner;

public class Solution {

    // 에라토스 테네스 체
    public int solution(int n) {
        int[] result = new int[n+1];

        result[0]=1;
        result[1]=1;
        int count = 0;
        for (int i=2; i<=n; i++){
            if(result[i]==0) {
                count++;
                for (int j=i*2; j<=n; j+=i) { // 배수를 안에서 판단단한다.. 핵심
                    result[j] = 1;
                }
            }
        }
        return count;
    }

    public int answer(int n) {
        int[] result = new int[n+1];
        int count = 0;
        for (int i=2; i<=n; i++){
            if(result[i]==0) {
                count++;
                for (int j=i; j<=n; j+=i) { // 배수를 안에서 판단단한다.. 핵심
                    result[j] = 1;
                }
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

        int result = solution.solution(n);
        System.out.print(result);

    }
}