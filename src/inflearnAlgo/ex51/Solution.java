package inflearnAlgo.ex51;

import java.util.*;


/**
 9 3
 1 2 3 4 5 6 7 8 9

 * */
public class Solution {
    public int solution(int n, int m, int[] array) {
        int lt = Arrays.stream(array).max().getAsInt();
        int rt = Arrays.stream(array).sum();
        int ans = 0;

        while (lt <= rt) {                       // 1. 용량 후보 고르기
            int mid = (lt + rt) / 2;
            if (count(array, mid) <= m) {        // 2~3. 장수 세서 비교
                ans = mid;
                rt = mid - 1;
            } else {
                lt = mid + 1;
            }
        }
        return ans;
    }

    private int count(int[] array, int mid) {   // 용량 mid일 때 필요한 장수
        int cnt = 1;
        int sum = 0;
        for (int x : array) {
            if (sum + x > mid) {                 // m이 아니라 mid와 비교
                cnt++;
                sum = x;
            } else {
                sum += x;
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
