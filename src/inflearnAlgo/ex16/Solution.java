package inflearnAlgo.ex16;

import java.util.Scanner;

public class Solution {

    public int[] solution(int n) {
        int[] array = new int[n];
        array[0]=1;
        array[1]=1;
        int sum = 0;
        for (int i=1; i<n-1; i++){
            sum=array[i-1]+array[i];
            array[i+1]=sum;
        }
        return array;
    }

    public String answer(int n) {
        return null;
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] result = solution.solution(n);
        for (int i=0; i<result.length; i++){
            System.out.print(result[i]+" ");
        }
    }
}