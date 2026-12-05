package inflearnAlgo.ex02;

import java.util.Scanner;

public class Solution {

    String solution(String string){

        StringBuilder sb = new StringBuilder();
        for (Character ch : string.toCharArray()) {

            if('A' <= ch && ch <= 'Z'){
                sb.append(Character.toLowerCase(ch));
            }else if('a' <= ch && ch <= 'z'){
                sb.append(Character.toUpperCase(ch));
            }else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }

    String answer(String string){

        String answer = "";
        for (Character x : string.toCharArray()) {
            if(Character.isLowerCase(x)){
                answer += Character.toUpperCase(x);
            }else if(Character.isUpperCase(x)){
                answer += Character.toLowerCase(x);
            }

        }
        return answer;
    }
}

class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        Solution s=new Solution();
        String string=in.nextLine();
        System.out.println(s.solution(string));
    }
}