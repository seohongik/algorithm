package inflearnAlgo.ex50;

import java.util.*;

public class Solution {
    public int  solution(int n,int m, int[] array){
        Arrays.sort(array);

        int lt = 0;
        int rt = array.length-1;
        while (lt<=rt) {
            int mid = (lt + rt) / 2;
            if (array[mid] < m) {
                lt = mid + 1;
            } else {
                rt = mid - 1;
            }
        }
        return lt+1;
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
            array[i] = sc.nextInt();;
        }

        int result =solution.solution(n, m, array);
        System.out.println(result);

    }
}
