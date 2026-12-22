package inflearnAlgo.ex19;

import java.util.Arrays;
import java.util.Scanner;

public class Solution {

    public int solution(int n ,int[] array) {

        // 합 배열 공식 이용함
        int[] sum = new int[array.length+1];

        sum[0]=array[0];
        for (int i=1; i<sum.length-1; i++) {

            if (array[i] == 1) {
                array[i] = array[i - 1] + 1;
            }
            sum[i] = sum[i - 1] + array[i];
        }
        return sum[n]==0?sum[n-1]:sum[n];
    }

    public int answer(int n,int[] array) {
        int ans = 0;
        int cnt = 0;
        for (int i = 0; i <= n; i++) {
            if(array[i]==1) {
                cnt++;
                ans += cnt;
            }else {
                cnt = 0;
            }
        }
        return ans;
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] array = new int[n];
        int i=0;
        while (n-- >0){
            array[i]=sc.nextInt();
            i++;
        }

        int result = solution.solution(i,array);
        System.out.println(result);
    }
}