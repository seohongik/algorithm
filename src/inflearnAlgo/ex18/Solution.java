package inflearnAlgo.ex18;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Solution {

    public List<Integer> solution(int n, int[] array) {

        List<Integer> list = new ArrayList<>();
        for (int i=0; i<array.length; i++) {
            StringBuilder sb = new StringBuilder();
            array[i]=Integer.parseInt(sb.append(array[i]).reverse().toString());
            if(judge(array[i])==0){
                list.add(array[i]);
            }
        }

        return list;
    }

    private int judge(int n){
        int[] result = new int[n+1];
        result[0]=1;
        result[1]=1;
        for (int i=2; i<=n; i++){
            if(result[i]==0) {
                for (int j=i*2; j<=n; j+=i) { // 배수를 안에서 판단단한다.. 핵심
                    result[j] = 1;
                }
            }
        }
        return result[n];
    }

    public List<Integer> answer(int n , int[] array) {
        List<Integer> list = new ArrayList<>();
        for (int i=0; i<n; i++){
            int temp = array[i];
            int res = 0;
            while (temp>0){ // 뒤집기
                int t = temp%10;
                res = res*10+t;
                temp /= 10;
            }

            if(isPrime(res)){
                list.add(temp);
            }
        }
        return list;
    }

    private boolean isPrime(int n){
        if(n==1) return false;
        for (int i=2; i<=n; i++){
            if(n%i==0) return false;
        }
        return true;
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] array = new int[n];
        int i=0;
        while (n-- >0){
            array[i]=sc.nextInt();
            i++;
        }

        List<Integer> resultList = solution.solution(n, array);
        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < resultList.size(); k++) {
            if (k > 0) sb.append(" ");
            sb.append(resultList.get(k));
        }
        System.out.println(sb);
    }
}