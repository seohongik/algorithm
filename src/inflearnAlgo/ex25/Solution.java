package inflearnAlgo.ex25;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
public class Solution {

    public int[] solution(int[] arrayA, int[] arrayB) {
        int p1 = 0, p2 = 0, i = 0;
        int[] result = new int[arrayA.length + arrayB.length];

        while (p1 < arrayA.length && p2 < arrayB.length) {
            if (arrayA[p1] < arrayB[p2]) {
                result[i++] = arrayA[p1++];   // A가 작으면 A만 넣고 A 포인터 이동
            } else {
                result[i++] = arrayB[p2++];   // 아니면 B만 넣고 B 포인터 이동
            }
        }
        while (p1 < arrayA.length) result[i++] = arrayA[p1++];  // 남은 A
        while (p2 < arrayB.length) result[i++] = arrayB[p2++];  // 남은 B

        return result;
    }

    public int[] answer(int[] arrayA, int[] arrayB) {
        return null;
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arrayA = new int[n];

        for (int i=0; i<n; i++){
            arrayA[i]= sc.nextInt();
        }
        int m = sc.nextInt();
        int[] arrayB = new int[m];
        for (int j =0; j<m; j++){
            arrayB[j]= sc.nextInt();
        }
        int[] result = solution.solution(arrayA,arrayB);
        for (int i=0; i<result.length; i++){

            if(i<result.length-1) {
                System.out.print(result[i] + "  ");
            }else {
                System.out.print(result[i]);
            }
        }
    }
}