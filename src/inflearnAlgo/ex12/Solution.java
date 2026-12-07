package  inflearnAlgo.ex12;

import java.util.Scanner;

public  class Solution {

    public String solution(int n,String s){
        StringBuilder sb = new StringBuilder();
        s=s.replace("#","1").replace("*","0");
        String[] array = new String[n];

        int idx =0;
        for (int i=0; i<s.length(); i+=7){
            array[idx]=(s.substring(i,i+7));
            idx++;
        }

        for (String s1:array){
            String result=Integer.toString(Integer.parseInt(s1,2),10);
            char ch = (char) (Integer.parseInt(result));
            sb.append(ch);
        }

        return sb.toString();
    }

    public String answer(String string){

        return "";
    }
}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        System.out.println(solution.solution(sc.nextInt(),sc.next()));
    }
}
