package inflearnAlgo.ex39;

import java.util.Objects;
import java.util.Scanner;
import java.util.Stack;

public class Solution {

    /*
352+*9-

3*(5+2)-9

12
    * */

    public int solution(String str) {

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < str.length(); i++) {

            if(Character.isDigit(str.charAt(i))){
                stack.push(str.charAt(i) - '0');
            }else {
                int b =stack.pop();
                int a = stack.pop();

                if(str.charAt(i) == '-'){
                    int result = a - b;
                    stack.push(result);
                }else if(str.charAt(i) == '+'){
                    stack.push(a + b);
                }else if(str.charAt(i) == '*'){
                    stack.push(a * b);
                }else {
                    stack.push(a / b);
                }
            }

        }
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