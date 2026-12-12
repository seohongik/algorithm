package inflearnAlgo.ex08;

import java.util.Scanner;

public  class Solution {

    public String solution(String string){

        string = string.toLowerCase();
        string=  string.replace(" ","");
        string = string.replaceAll("[^a-z]", "");
        int lt =0;
        int rt = string.length()-1;

        while (lt<rt){
            if(string.charAt(lt)!=string.charAt(rt)){
                return "NO";
            }
            lt++;
            rt--;
        }

        return "YES";
    }

    public String answer(String string){

        String answer = "NO";
        string = string.toUpperCase().replaceAll("[^A-Z]","");
        String temp = string;

        StringBuffer sb = new StringBuffer();
        temp=sb.append(temp).reverse().toString();

        if(string.equals(temp)){
            answer = "YES";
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
