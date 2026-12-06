package inflearnAlgo.ex05;

import java.util.List;
import java.util.Scanner;

public class Solution {

    String solution(String string){

        int lt, rt;
        lt = 0;
        rt = string.length()-1;

        char[] array = string.toCharArray();

        while (lt < rt) {
            if (!Character.isLetter(array[lt])) {
                lt++;
            } else if (!Character.isLetter(array[rt])) {
                rt--;
            } else {
                char temp = array[lt];
                array[lt] = array[rt];
                array[rt] = temp;
                lt++;
                rt--;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i=0; i<array.length; i++){
            sb.append(array[i]);
        }
        
        return sb.toString();
    }

    String answer(String string){
        String answer = "";
        char[] s = string.toCharArray();

        int lt=0, rt=s.length-1;

        while (lt < rt) {
            if (!Character.isAlphabetic(s[lt])) {
                lt++;
            } else if (!Character.isAlphabetic(s[rt])) {
                rt--;
            } else {
                char temp = s[lt];
                s[lt] = s[rt];
                s[rt] = temp;
                lt++;
                rt--;
            }
        }

        answer = String.valueOf(s);
        return answer;
    }

}

class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        Solution s=new Solution();
        System.out.println(s.answer(in.next()));
    }
}