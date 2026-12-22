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


    public int[] answer(int n) {

        int[] array = new int[n];
        array[0]=1;
        array[1]=1;
        int sum = 0;
        for (int i=2; i<n; i++){
            sum=array[i-2]+array[i-1];
            array[i+1]=sum;
        }
        return array;
    }

    public void answer2(int n) {

        int a = 1;
        int b = 1;
        int c = 0;
        System.out.print(a+" "+b+" ");
        for (int i = 2; i<n; i++){
            c = a+b;
            System.out.print(c+" ");
            a = b;
            b = c;
        }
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