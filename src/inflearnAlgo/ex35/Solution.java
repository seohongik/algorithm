package inflearnAlgo.ex35;

import java.util.*;

public class Solution {

    public int solution(int n, int a , int[] array) {
        Set<Integer> set = new TreeSet<>(Collections.reverseOrder());
        for (int i=0; i<array.length; i++){

            for (int j=i+1; j<array.length; j++){

                for (int k=j+1; k<array.length; k++){
                    set.add(array[i]+array[j]+array[k]);
                }

            }

        }
        int cnt = 0;
        for (int x : set) {
            cnt++;
            if (cnt == a) return x;
        }
        return -1;

    }

}

class Main {

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(solution.solution(n, k, arr));
    }
}