package inflearnAlgo.ex07;

import java.util.*;

public class Solution {

    String solution(String string){
        string = string.toLowerCase();
        for (int i=0,j=string.length()-1; i<string.length()/2; i++,j--){
            if(string.charAt(i)!=string.charAt(j)){
                return "NO";
            }
        }
        return "YES";
    }

    String solution2(String string){
        string = string.toLowerCase();
        List<Character> lst= new ArrayList<>();
        for (int i=0; i<string.length()/2; i++){
            lst.add(string.charAt(i));
            lst.add(string.charAt(string.length()-1-i));
        }
        int lt = 0;
        int rt = lt+1;

        while (rt < lst.size()-1){
            if(!lst.get(lt).equals(lst.get(rt))){
                return "NO";
            }
            lt+=2;
            rt=lt+1;
        }
        return "YES";

    }

    String answer(String string){

        string = string.toLowerCase();
        for (int i=0; i<string.length()/2; i++){
            if(string.charAt(i)!=string.charAt(string.length()-1-i)){
                return "NO";
            }
        }
        return "YES";
    }

}

class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        Solution s=new Solution();
        System.out.println(s.solution2(in.next()));
    }
}