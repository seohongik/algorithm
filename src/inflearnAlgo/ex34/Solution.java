package inflearnAlgo.ex34;

import java.util.*;

public class Solution {

    public int solution(String s, String t) {
        Map<Character, Integer> tMap = new HashMap<>();
        Map<Character, Integer> sMap = new HashMap<>();

        for (char c : t.toCharArray()) {
            tMap.put(c, tMap.getOrDefault(c, 0) + 1);       // t의 글자 개수
        }

        char[] array = s.toCharArray();
        int k = t.length();
        for (int i = 0; i < k; i++) {
            sMap.put(array[i], sMap.getOrDefault(array[i], 0) + 1);  // s의 첫 창
        }

        int lt = 0, rt = k, count = 0;
        while (rt < array.length) {
            if (sMap.equals(tMap)) count++;

            sMap.put(array[lt], sMap.get(array[lt]) - 1);   // 나가는 글자
            if (sMap.get(array[lt]) == 0) sMap.remove(array[lt]);
            sMap.put(array[rt], sMap.getOrDefault(array[rt], 0) + 1);  // 들어오는 글자
            lt++;
            rt++;
        }
        if (sMap.equals(tMap)) count++;                     // 마지막 창
        return count;
    }

}

class Main{

    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        String t = sc.next();
        System.out.print(solution.solution(s, t));

    }
}