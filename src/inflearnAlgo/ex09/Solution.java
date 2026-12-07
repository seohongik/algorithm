package inflearnAlgo.ex09;

import java.util.Scanner;

public  class Solution {

    public int solution(String string){

        string = string.toLowerCase();
        string = string.replaceAll("[a-z]", "");

        return Integer.parseInt(string);
    }

    public int answer(String string){


        return 0;
    }
}

class Main{

    public static void main(String[] args) {

        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        System.out.println(solution.solution(sc.nextLine()));
    }
}
