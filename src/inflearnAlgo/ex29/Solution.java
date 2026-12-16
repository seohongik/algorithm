package inflearnAlgo.ex29;

import java.util.Scanner;
import java.util.stream.IntStream;

public class Solution {

    public int solution(int k) {
        int[] a = IntStream.range(1,k+1).toArray();
        int lt =0;
        int rt =0;
        int count =0;
        while (rt<a.length){
            int sum = (a[lt] + a[rt]) * (a[rt] - a[lt] + 1) /2;

            if(sum>k){
                lt++;
            }else {
                rt++;
            }
            if(sum==k){
                count++;
            }

        }
        return count-1;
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