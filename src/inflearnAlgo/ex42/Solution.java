package inflearnAlgo.ex42;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Solution {

    public String solution(String required , String all) {

        Queue<Character> queue = new LinkedList<>();

        for (int i=0; i<required.length(); i++){
            queue.offer(required.charAt(i));
        }

        for (int i=0; i<all.length(); i++){

            if(!queue.isEmpty()) {
                if (queue.peek() == all.charAt(i)) {
                    queue.poll();
                }
            }

        }

        if(queue.isEmpty()){
            return "YES";
        }

        return "NO";
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        String required = sc.next();
        String all = sc.next();;
        String result = solution.solution(required,all);
        System.out.print(result);
    }
}