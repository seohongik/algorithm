package inflearnAlgo.ex06;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Solution {

    String solution(String string){

        Set<String> set = new HashSet<String>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < string.length(); i++) {

            if(set.add(String.valueOf(string.charAt(i)))){
                sb.append(string.charAt(i));
            }
        }


        
        return sb.toString();
    }

    String answer(String string){

        StringBuilder sb = new StringBuilder();
        for (int i =0; i < string.length(); i++){
            if(i==string.indexOf(string.charAt(i))){
                sb.append(string.charAt(i));
            }
        }
        return sb.toString();
    }

}

class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        Solution s=new Solution();
        System.out.println(s.solution(in.next()));
    }
}