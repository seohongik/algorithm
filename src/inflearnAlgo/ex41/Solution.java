package inflearnAlgo.ex41;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Solution {

    public int solution(int n , int m) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i=1; i<=n; i++){
            queue.offer(i);
        }
        int cnt=1;
        while (queue.size()!=1){
            if(cnt%m==0){
                queue.poll();
            }else {
                queue.offer(queue.poll());
            }
            cnt++;
        }

        return queue.peek();
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int result = solution.solution(n,m);
        System.out.print(result);
    }
}