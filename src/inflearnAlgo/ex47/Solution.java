package inflearnAlgo.ex47;

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;



public class Solution {

/*
5 9
1 2 3 2 6 2 3 5 7

7 5 3 2 6
**/
    public int[]  solution(int n,int m ,int[] array ){

        Deque<Integer> cache = new LinkedList<>();
        cache.addFirst(array[0]);
        for (int i = 1; i < array.length; i++) {

            boolean cacheMiss = !cache.contains(array[i]);
            if (cacheMiss) {
                cache.addFirst(array[i]);
            }

            boolean cacheHit = cache.contains(array[i]);

            if (cacheHit) {
                cache.remove(array[i]);
            }
            cache.addFirst(array[i]);

            boolean full = cache.size()>n;
            if(full){
                cache.removeLast();
            }

        }

        return cache.stream().mapToInt(Integer::intValue).toArray();
    }

    private static void swap(int[] a, int i, int j) {
        int swap = a[i];
        a[i] = a[j];
        a[j] = swap;
    }

}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] lru = new int[m];
        for (int i=0; i<m; i++){
            lru[i]= sc.nextInt();;
        }
        int[] sorted=solution.solution(n,m,lru);
        for (int x: sorted){
            System.out.print(x+" ");
        }
    }
}