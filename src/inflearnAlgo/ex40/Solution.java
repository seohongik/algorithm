package inflearnAlgo.ex40;


import java.util.Scanner;
import java.util.Stack;

public class Solution {

    //()(((()())(())()))(())
    public int solution(String string) {

        Stack<Character> stack = new Stack<>();
        int ans =0;

        for (int i=0; i<string.length(); i++){

            if(string.charAt(i)=='('){
                stack.push(string.charAt(i));
            }else {
                stack.pop();
                if(string.charAt(i-1)=='('){ // 자르기
                    ans+=stack.size();
                }else {
                    ans++;
                }
            }
        }
        return ans;
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        String string = sc.next();
        int result = solution.solution(string);
        System.out.print(result);
    }
}