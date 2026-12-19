package inflearnAlgo.ex32;

import java.util.*;

public class Solution {

    public String  solution(String string1,  String string2) {

        Map<Character,Integer> map1 = new TreeMap<>();
        Map<Character,Integer> map2 = new TreeMap<>();

        for (int i=0;i<string1.length();i++){
            map1.put(string1.charAt(i),map1.getOrDefault(string1.charAt(i),0)+1);
            map2.put(string2.charAt(i),map2.getOrDefault(string2.charAt(i),0)+1);
        }

        if(map1.equals(map2)){
            return "YES";
        }

        return "NO";
    }

}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        String string1 = sc.next();
        String string2 = sc.next();
        String result = solution.solution(string1,string2);
        System.out.print(result);
    }
}