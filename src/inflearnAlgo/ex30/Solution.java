package inflearnAlgo.ex30;

import java.util.Scanner;


public class Solution {

    public int solution(int k,int[] a) {

        int lt = 0, rt = 0, cnt = 0, max = 0;
        while (rt < a.length) {
            if (cnt <= k) {                      // 아직 여유가 있으면 오른쪽으로 확장
                if (a[rt] == 0) cnt++;
                rt++;
            } else {                             // 0이 넘치면 왼쪽을 당김
                if (a[lt] == 0) cnt--;
                lt++;
            }
            if (cnt <= k) max = Math.max(max, rt - lt);  // rt가 이미 한 칸 넘어가 있어서 +1 없음
        }
        return max;
    }

}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] a = new int[n];
        for (int i=0; i<a.length; i++){
            a[i]=sc.nextInt();
        }
        int result = solution.solution(k,a);
        System.out.print(result);
    }
}