package inflearnAlgo.ex37;

import java.util.Scanner;
import java.util.Stack;

public class Solution {

    //  (A(BC)D)EF(G(H)(IJ)K)LM(N)
    //  EFLM
    public String solution(String str) {

        Stack<Character> stack = new Stack<>();
        int p1 =0;
        while (p1 < str.length()) {

            stack.push(str.charAt(p1)); // 다 담고

            if(str.charAt(p1) == ')') { // )를 만나면
                while (stack.peek() != '(') { // (여기 까지 제거후
                    stack.pop();
                }
                stack.pop(); // 남은 글자 예 A를 한번더 제거
            }
            p1++;

        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < stack.size(); i++) {
            sb.append(stack.get(i));
        }
        return sb.toString();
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