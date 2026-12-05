package inflearnAlgo.ex01;

import java.util.Scanner;
import java.util.Arrays;
import java.util.Locale;
public class Solution{
    int count;
    int  solution(String string , char ch) {
        Arrays.stream(string.toLowerCase(Locale.ROOT).split("")).forEach(x -> {
            if (x.equals(String.valueOf(ch).toLowerCase(Locale.ROOT))) {
                count++;
            }
        });
        return count;
    }

    int  answer(String string , char ch) {
        int answer = 0;
        string = string.toUpperCase();
        ch = Character.toUpperCase(ch);
        for (int i = 0; i < string.length(); i++) {
            if (string.charAt(i) == ch) {
                answer++;
            }
        }
        return answer;
    }
}


class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        Solution s=new Solution();
        String string=in.next();
        int result=s.solution(string,in.next().charAt(0));
        System.out.println(result);
    }
}
