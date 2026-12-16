package inflearnAlgo.ex27;
import java.util.Arrays;
import java.util.Scanner;

public class Solution {

    public int solution(int k ,int[] a) {
        int lt = 0;
        int rt = 0;
        int count = 0;
        int sum = 0;
        int max = 0;
        while (rt<a.length) {

            if (count < k) {
                sum += a[rt];
            } else if (count == k) {
                lt++;
                rt = lt;
                max = Math.max(max, sum);
                count = 0;
                sum = a[lt];
            }
            rt++;
            count++;
        }
        return max;
    }

    public int solution2(int k ,int[] a) {
        int lt = 0;
        int rt = k;
        int sum = 0;
        int max = 0;
        while (rt<a.length) {
            max =Math.max(sum,max);
            if(lt<rt){
                sum += a[lt];
                lt++;
            }else {
                lt= rt-k+1;
                sum=0;
                rt++;
            }

        }
        return max;
    }

    public int solution3(int k, int[] a) {
        int sum = 0;
        for (int i = 0; i < k; i++) sum += a[i];   // 첫 구간
        int max = sum;

        for (int i = k; i < a.length; i++) {
            sum += a[i] - a[i - k];                 // 들어오는 값 더하고, 나가는 값 빼기
            max = Math.max(max, sum);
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
        int[] array = new int[n];
        for (int i=0; i< array.length; i++){
            array[i]= sc.nextInt();
        }

        int result = solution.solution2( k ,array);
        System.out.print(result);
    }
}