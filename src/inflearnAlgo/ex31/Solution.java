package inflearnAlgo.ex31;

import java.util.*;

public class Solution {

    public char solution(String string) {

        Map<Character,Integer> map = new HashMap<>();
        for (int i=0; i<string.length(); i++){
            map.put(string.charAt(i),map.getOrDefault(string.charAt(i),0)+1);
        }

        int max =0;
        char key =0;
        for (int i='A'; i<='C'; i++){

            int values=map.get((char)i);

            if(values>max){
                max=values;
                key = (char)i;
            }

        }

        return key;

    }

}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String string = sc.next();
        char result = solution.solution(string);
        System.out.print(result);
    }
}