package inflearnAlgo.ex09;

import java.util.Scanner;

public  class Solution {

    public int solution(String string){

        string = string.toLowerCase();
        string = string.replaceAll("[a-z]", "");

        return Integer.parseInt(string);
    }

    public int answer(String string){

        int answer = 0;
        for(char ch : string.toCharArray()){
            if(ch >= 48 && ch <= 57){
                answer= answer *10 + (ch - 48);
            }
        }
        return answer;
    }
}

class Main{

    public static void main(String[] args) {

        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        System.out.println(solution.solution(sc.nextLine()));
    }
}
