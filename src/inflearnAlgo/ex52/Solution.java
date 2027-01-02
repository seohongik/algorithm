package inflearnAlgo.ex52;

import java.util.Arrays;
import java.util.Scanner;


/**
 9 3
 1 2 3 4 5 6 7 8 9

 * */
public class Solution {
    public int solution(int n, int m, int[] array) {
        Arrays.sort(array);
        System.out.println(Arrays.toString(array));
        int lt = 1;
        int rt = array[n - 1]-array[0];
        int mid = 0;
        int ans = rt-lt;
        while (lt <= rt) {
            mid = (rt+lt) / 2;
            if (count(array, mid) >= m) {   // m마리 이상 놓을 수 있으면
                ans = mid;                  // 가능 → 기억하고
                lt = mid + 1;               // 더 먼 거리도 되는지 시도
            } else {
                rt = mid - 1;
            }
        }

        return ans;
    }

    private int count(int[] array, int mid) {   // 용량 mid일 때 필요한 장수

        int cnt = 1;
        int last = array[0];
        for (int x : array) {
            if(x-last>=mid){
                cnt++;
                last = x;
            }
        }
        return cnt;
    }
}

class Main {

    public static void main(String[] args){
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int m= sc.nextInt();
        int[] array = new int[n];
        for (int i=0; i<array.length; i++){
            array[i] = sc.nextInt();
        }
        int result =solution.solution(n, m, array);
        System.out.println(result);

    }
}
