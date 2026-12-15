package inflearnAlgo.ex26;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Solution {

    public List<Integer> solution(int[] a,int[] b) {
        int max = Math.max(a.length,b.length);
        a=Arrays.copyOfRange(a,0,max);
        b=Arrays.copyOfRange(b,0,max);
        Arrays.sort(a);
        Arrays.sort(b);
        int p1=0;
        int p2=0;
        List<Integer> result = new ArrayList<>();
        while (p1<max && p2<max){

           if(a[p1]==b[p2]){
               result.add(a[p1]);
               p1++;
               p2++;
           }else if(a[p1]<b[p2]){
               p1++;
            }else {
               p2++;
           }
        }
        return result;
    }

    public int answer(int n) {
        return 0;
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arrayA = new int[n];
        for (int i=0; i< arrayA.length; i++){
            arrayA[i]= sc.nextInt();
        }
        int m = sc.nextInt();
        int[] arrayB = new int[m];
        for (int j =0; j<arrayB.length; j++){
            arrayB[j]= sc.nextInt();
        }
        List<Integer> result = solution.solution(arrayA,arrayB);

        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < result.size(); k++) {
            if (k > 0) sb.append(" ");
            sb.append(result.get(k));
        }
        System.out.print(sb);
    }
}