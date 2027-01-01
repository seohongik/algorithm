package inflearnAlgo.ex40;

import java.util.Scanner;
import java.util.Stack;

public class Solution {

    /*
()(((()())(())()))(())
    * */

    public int solution(String str) {

        Stack<Integer> stack = new Stack<>();


        return stack.peek();
    }

}

class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        String str = sc.next();

        System.out.print(solution.solution(str));
    }
}