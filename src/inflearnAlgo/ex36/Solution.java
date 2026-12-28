package inflearnAlgo.ex36;

import java.util.*;

public class Solution {

    public String solution(String str) {
        Stack<Character> stack = new Stack<>();
        if(str.length()%2==1) {
            return "NO";
        }
        int p1 = 0;
        if(str.charAt(0)==')'){
            return "NO"; // 처음 부터 잘못 된 괄호
        }
        while (p1 < str.length()) {
            if(str.charAt(p1)=='(') {
                stack.push(str.charAt(p1)); // 만약 열린 괄호면 push
                p1++; // 포인터 이동
            }else {

                if(stack.isEmpty()){
                    return "NO"; // 포인트 이동할게 없으니까 NO
                }

                if(stack.peek() == '(' && str.charAt(p1) == ')') {
                    p1++; // 올바른 괄호이면 포인터 하나 옮김
                    stack.pop();
                }
            }

        }

        if(stack.isEmpty()){
            return "YES";
        }
        return "NO";

    }

    public String solution2(String str) {
        int cnt = 0;
        for (char c : str.toCharArray()) {
            if (c == '(') cnt++;
            else if (--cnt < 0) return "NO";   // 닫을 괄호가 없으면 바로 실패
        }
        return cnt == 0 ? "YES" : "NO";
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