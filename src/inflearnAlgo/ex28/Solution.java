package inflearnAlgo.ex28;

import java.util.Scanner;

public class Solution {

    public int solution(int k ,int[] a) {
        int lt =0;
        int rt =0;
        int count =0;
        int sum = 0;
        while (rt<a.length){
            if(sum<=k){
                sum +=a[rt];
                rt++;
            }
            if(sum>k){
                sum-=a[lt];
                lt++;
            }
            if(sum==k){
                count++;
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
        int k = sc.nextInt();
        int[] array = new int[n];
        for (int i=0; i< array.length; i++){
            array[i]= sc.nextInt();
        }

        int result = solution.solution( k ,array);
        System.out.print(result);
    }
}